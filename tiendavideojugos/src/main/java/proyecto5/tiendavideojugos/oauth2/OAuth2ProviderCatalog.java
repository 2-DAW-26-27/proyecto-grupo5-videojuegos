package proyecto5.tiendavideojugos.oauth2;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class OAuth2ProviderCatalog {

    private static final Logger logger = LoggerFactory.getLogger(OAuth2ProviderCatalog.class);

    private static final Map<String, String[]> STYLES = Map.of(
            "facebook", new String[]{"bi-facebook", "btn-facebook"},
            "github",   new String[]{"bi-github",   "btn-dark"},
            "google",   new String[]{"bi-google",   "btn-outline-danger"},
            "gitlab",   new String[]{"bi-gitlab",   "btn-warning"},
            "discord",  new String[]{"bi-discord",  "btn-primary"}
    );

    public record ProviderInfo(String id, String name, String iconClass, String cssClass) {
    }

    private final List<ProviderInfo> providers;

    public OAuth2ProviderCatalog(ObjectProvider<ClientRegistrationRepository> repositoryProvider) {
        List<ProviderInfo> loaded = new ArrayList<>();
        ClientRegistrationRepository repository = repositoryProvider.getIfAvailable();

        if (repository instanceof Iterable<?> iterable) {
            for (Object item : iterable) {
                if (item instanceof ClientRegistration reg) {
                    String id = reg.getRegistrationId().toLowerCase();
                    String name = reg.getClientName() != null ? reg.getClientName() : id;
                    String[] style = STYLES.getOrDefault(id, new String[]{"bi-box-arrow-in-right", "btn-secondary"});
                    loaded.add(new ProviderInfo(id, name, style[0], style[1]));
                }
            }
        }
        this.providers = Collections.unmodifiableList(loaded);
    }

    @PostConstruct
    void logConfiguredProviders() {
        List<String> ids = providers.stream().map(ProviderInfo::id).toList();
        logger.info("Proveedores OAuth2 configurados: {}", ids);
    }

    public List<ProviderInfo> getProviders() {
        return providers;
    }

    public Optional<ProviderInfo> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }
        return providers.stream()
                .filter(p -> p.id().equalsIgnoreCase(id))
                .findFirst();
    }
}
