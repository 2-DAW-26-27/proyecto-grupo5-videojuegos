package proyecto5.tiendavideojugos.specifications;

import org.springframework.data.jpa.domain.Specification;
import proyecto5.tiendavideojugos.entities.Desarrolladora;

/** Filtros opcionales para el listado de Desarrolladora. */
public class DesarrolladoraSpecifications {

    public static Specification<Desarrolladora> hasNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return (root, query, cb) -> cb.conjunction();
        return (root, query, cb) -> cb.like(cb.lower(root.get("nombre")), "%" + nombre.trim().toLowerCase() + "%");
    }

    public static Specification<Desarrolladora> hasPaisOrigen(String paisOrigen) {
        if (paisOrigen == null || paisOrigen.isBlank()) return (root, query, cb) -> cb.conjunction();
        return (root, query, cb) -> cb.like(cb.lower(root.get("paisOrigen")), "%" + paisOrigen.trim().toLowerCase() + "%");
    }
}
