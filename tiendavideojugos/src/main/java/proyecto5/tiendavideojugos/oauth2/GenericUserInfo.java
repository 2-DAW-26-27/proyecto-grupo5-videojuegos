package proyecto5.tiendavideojugos.oauth2;
import java.util.Map;
public class GenericUserInfo extends OAuth2UserInfo {
    private final String provider;
    private final String fallbackId;
    public GenericUserInfo(String provider, String fallbackId, Map<String, Object> attributes) {
        super(attributes);
        this.provider = provider.toLowerCase();
        this.fallbackId = fallbackId;
    }
    @Override
    public String getProvider() {
        return provider;
    }
    @Override
    public String getId() {
        String id = firstNonBlank("id", "sub");
        return id != null ? id : fallbackId;
    }
    @Override
    public String getUsername() {
        return firstNonBlank("username", "login", "preferred_username", "email", "name");
    }
    @Override
    public String getEmail() {
        return stringAttr("email");
    }
    @Override
    public boolean isEmailVerified() {
        Object verified = attributes != null ? attributes.get("email_verified") : null;
        return Boolean.TRUE.equals(verified) || "true".equalsIgnoreCase(String.valueOf(verified));
    }
    @Override
    public String getName() {
        return firstNonBlank("name", "global_name", "username", "login");
    }
    @Override
    public String getAvatarUrl() {
        return firstNonBlank("avatar_url", "picture");
    }
    private String firstNonBlank(String... keys) {
        for (String key : keys) {
            String val = stringAttr(key);
            if (val != null && !val.isBlank()) {
                return val;
            }
        }
        return null;
    }
}