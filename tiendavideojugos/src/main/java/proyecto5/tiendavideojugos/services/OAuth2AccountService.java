package proyecto5.tiendavideojugos.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import proyecto5.tiendavideojugos.entities.User;
import proyecto5.tiendavideojugos.entities.UserIdentity;
import proyecto5.tiendavideojugos.oauth2.OAuth2UserInfo;
import proyecto5.tiendavideojugos.repositories.UserIdentityRepository;
import proyecto5.tiendavideojugos.repositories.UserRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OAuth2AccountService {

    private final UserIdentityRepository identityRepository;
    private final UserRepository userRepository;

    public OAuth2AccountService(UserIdentityRepository identityRepository, UserRepository userRepository) {
        this.identityRepository = identityRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Optional<User> resolveUser(OAuth2UserInfo info) {
        Optional<UserIdentity> existing = identityRepository.findByProviderAndProviderUserId(info.getProvider(), info.getId());
        if (existing.isPresent()) {
            UserIdentity identity = existing.get();
            identity.setLastLoginAt(LocalDateTime.now());
            identity.setProviderUsername(info.getUsername());
            identity.setAvatarUrl(info.getAvatarUrl());
            identityRepository.save(identity);
            return Optional.of(identity.getUser());
        }

        if (info.isEmailVerified() && info.getEmail() != null && !info.getEmail().isBlank()) {
            Optional<User> userByEmail = userRepository.findByEmailIgnoreCase(info.getEmail());
            if (userByEmail.isPresent()) {
                link(userByEmail.get().getId(), info);
                return userByEmail;
            }
        }
        return Optional.empty();
    }

    @Transactional
    public void link(Long userId, OAuth2UserInfo info) {
        Optional<UserIdentity> existingIdentity = identityRepository.findByProviderAndProviderUserId(info.getProvider(), info.getId());
        if (existingIdentity.isPresent()) {
            if (!existingIdentity.get().getUser().getId().equals(userId)) {
                throw new IllegalStateException("Esta cuenta externa ya está vinculada a otro usuario.");
            }
            return;
        }

        if (identityRepository.findByUserIdAndProvider(userId, info.getProvider()).isPresent()) {
            throw new IllegalStateException("Ya tienes una cuenta vinculada con este proveedor.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        UserIdentity identity = new UserIdentity();
        identity.setProvider(info.getProvider());
        identity.setProviderUserId(info.getId());
        identity.setProviderUsername(info.getUsername());
        identity.setEmail(info.getEmail());
        identity.setAvatarUrl(info.getAvatarUrl());
        identity.setLinkedAt(LocalDateTime.now());
        identity.setLastLoginAt(LocalDateTime.now());
        identity.setUser(user);
        identityRepository.save(identity);
    }

    @Transactional
    public void unlink(Long userId, String provider) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        boolean hasPassword = user.getPassword() != null && !user.getPassword().isBlank();
        long linkedCount = identityRepository.countByUserId(userId);

        if (!hasPassword && linkedCount <= 1) {
            throw new IllegalStateException("No puedes desvincular tu único método de acceso sin tener contraseña local.");
        }

        identityRepository.findByUserIdAndProvider(userId, provider)
                .ifPresent(identityRepository::delete);
    }

    public List<UserIdentity> getIdentities(Long userId) {
        return identityRepository.findByUserIdOrderByProviderAsc(userId);
    }
}
