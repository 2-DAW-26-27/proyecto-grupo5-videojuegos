package proyecto5.tiendavideojugos.oauth2;
import java.util.Map;
public class FacebookUserInfo extends OAuth2UserInfo {
    public FacebookUserInfo(Map<String, Object> attributes) {
        super(attributes);
    }
    @Override
    public String getProvider() {
        return "facebook";
    }
    @Override
    public String getId() {
        return stringAttr("id");
    }
    @Override
    public String getUsername() {
        String email = getEmail();
        return (email != null && !email.isBlank()) ? email : getName();
    }
    @Override
    public String getEmail() {
        return stringAttr("email");
    }
    @Override
    public boolean isEmailVerified() {
        return false;
    }
    @Override
    public String getName() {
        return stringAttr("name");
    }
    @Override
    public String getAvatarUrl() {
        if (attributes == null) {
            return null;
        }
        Object pictureObj = attributes.get("picture");
        if (pictureObj instanceof Map<?, ?> pictureMap) {
            Object dataObj = pictureMap.get("data");
            if (dataObj instanceof Map<?, ?> dataMap) {
                Object urlObj = dataMap.get("url");
                if (urlObj != null) {
                    return String.valueOf(urlObj);
                }
            }
        }
        return null;
    }
}