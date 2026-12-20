package proyecto5.tiendavideojugos.repositories;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import proyecto5.tiendavideojugos.entities.UserIdentity;
import java.util.List;
import java.util.Optional;

public interface UserIdentityRepository extends JpaRepository<UserIdentity, Long> {
    @EntityGraph(attributePaths = "user")
    Optional<UserIdentity> findByProviderAndProviderUserId(String provider, String providerUserId);
    Optional<UserIdentity> findByUserIdAndProvider(Long userId, String provider);
    List<UserIdentity> findByUserIdOrderByProviderAsc(Long userId);
    long countByUserId(Long userId);
}
