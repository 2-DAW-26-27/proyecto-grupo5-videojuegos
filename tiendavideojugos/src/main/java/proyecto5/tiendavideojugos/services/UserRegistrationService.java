package proyecto5.tiendavideojugos.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import proyecto5.tiendavideojugos.entities.Role;
import proyecto5.tiendavideojugos.entities.User;
import proyecto5.tiendavideojugos.entities.UserIdentity;
import proyecto5.tiendavideojugos.oauth2.PendingOAuth2Registration;
import proyecto5.tiendavideojugos.repositories.RoleRepository;
import proyecto5.tiendavideojugos.repositories.UserIdentityRepository;
import proyecto5.tiendavideojugos.repositories.UserRepository;

import java.time.LocalDateTime;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserIdentityRepository identityRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(UserRepository userRepository,
                                   RoleRepository roleRepository,
                                   UserIdentityRepository identityRepository,
                                   PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.identityRepository = identityRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerClassic(String username, String email, String rawPassword) {
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new IllegalArgumentException("El nombre de usuario ya existe.");
        }
        if (email != null && !email.isBlank() && userRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("El correo electrónico ya está registrado.");
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setEmail(email != null && !email.isBlank() ? email.trim() : null);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setEnabled(true);
        user.getRoles().add(getDefaultUserRole());
        return userRepository.save(user);
    }

    @Transactional
    public User registerOAuth2(String username, String email, PendingOAuth2Registration pending) {
        if (userRepository.existsByUsernameIgnoreCase(username)) {
            throw new IllegalArgumentException("El nombre de usuario ya existe.");
        }
        if (email != null && !email.isBlank() && userRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException("El correo electrónico ya está registrado.");
        }

        User user = new User();
        user.setUsername(username.trim());
        user.setEmail(email != null && !email.isBlank() ? email.trim() : null);
        user.setPassword(null);
        user.setFirstName(pending.name());
        user.setEnabled(true);
        user.getRoles().add(getDefaultUserRole());
        User savedUser = userRepository.save(user);

        UserIdentity identity = new UserIdentity();
        identity.setProvider(pending.provider());
        identity.setProviderUserId(pending.providerUserId());
        identity.setProviderUsername(pending.providerUsername());
        identity.setEmail(pending.email());
        identity.setAvatarUrl(pending.avatarUrl());
        identity.setLinkedAt(LocalDateTime.now());
        identity.setLastLoginAt(LocalDateTime.now());
        identity.setUser(savedUser);
        identityRepository.save(identity);

        return savedUser;
    }

    public String suggestUsername(PendingOAuth2Registration pending) {
        String base = pending.providerUsername() != null ? pending.providerUsername() : pending.name();
        if (base == null || base.isBlank()) {
            base = pending.provider() + "_user";
        }
        if (base.contains("@")) {
            base = base.substring(0, base.indexOf('@'));
        }
        base = base.replaceAll("[^a-zA-Z0-9._-]", "").toLowerCase();
        if (base.isBlank()) {
            base = "user";
        }

        String candidate = base;
        int counter = 1;
        while (userRepository.existsByUsernameIgnoreCase(candidate)) {
            candidate = base + counter++;
        }
        return candidate;
    }

    private Role getDefaultUserRole() {
        return roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new IllegalStateException("No existe el rol ROLE_USER en la base de datos"));
    }
}
