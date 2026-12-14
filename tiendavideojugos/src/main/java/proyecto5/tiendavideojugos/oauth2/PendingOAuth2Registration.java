package proyecto5.tiendavideojugos.oauth2;

import java.io.Serializable;

public record PendingOAuth2Registration(
        String provider,
        String providerUserId,
        String providerUsername,
        String email,
        boolean emailVerified,
        String name,
        String avatarUrl
) implements Serializable {

    public static PendingOAuth2Registration from(OAuth2UserInfo info) {
        return new PendingOAuth2Registration(
                info.getProvider(),
                info.getId(),
                info.getUsername(),
                info.getEmail(),
                info.isEmailVerified(),
                info.getName(),
                info.getAvatarUrl()
        );
    }
}