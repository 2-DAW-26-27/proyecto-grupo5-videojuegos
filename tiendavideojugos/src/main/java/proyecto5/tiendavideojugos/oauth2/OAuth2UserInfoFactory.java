package proyecto5.tiendavideojugos.oauth2;
import org.springframework.security.oauth2.core.user.OAuth2User;
public final class OAuth2UserInfoFactory {
    private OAuth2UserInfoFactory() {
    }
    public static OAuth2UserInfo from(String registrationId, OAuth2User oAuth2User) {
        return switch (registrationId.toLowerCase()) {
            case "facebook" -> new FacebookUserInfo(oAuth2User.getAttributes());
            default -> new GenericUserInfo(registrationId, oAuth2User.getName(), oAuth2User.getAttributes());
        };
    }
}