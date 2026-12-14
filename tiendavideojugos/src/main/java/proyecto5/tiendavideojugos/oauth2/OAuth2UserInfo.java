package proyecto5.tiendavideojugos.oauth2;
import java.util.Map;
public abstract class OAuth2UserInfo {
    protected final Map<String, Object> attributes;
    protected OAuth2UserInfo(Map<String, Object> attributes) {
        this.attributes = attributes;
    }
    public Map<String, Object> getAttributes() {
        return attributes;
    }
    public abstract String getProvider();
    public abstract String getId();
    public abstract String getUsername();
    public abstract String getEmail();
    public abstract boolean isEmailVerified();
    public abstract String getName();
    public abstract String getAvatarUrl();
    protected String stringAttr(String key) {
        Object value = attributes != null ? attributes.get(key) : null;
        return value != null ? String.valueOf(value) : null;
    }
}
