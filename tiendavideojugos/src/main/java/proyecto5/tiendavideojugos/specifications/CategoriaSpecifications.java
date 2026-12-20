package proyecto5.tiendavideojugos.specifications;

import org.springframework.data.jpa.domain.Specification;
import proyecto5.tiendavideojugos.entities.Categoria;

/** Filtros opcionales para el listado de Categoria. */
public class CategoriaSpecifications {

    public static Specification<Categoria> hasNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return (root, query, cb) -> cb.conjunction();
        return (root, query, cb) -> cb.like(cb.lower(root.get("nombre")), "%" + nombre.trim().toLowerCase() + "%");
    }

    public static Specification<Categoria> isActiva(Boolean activa) {
        if (activa == null) return (root, query, cb) -> cb.conjunction();
        return (root, query, cb) -> cb.equal(root.get("activa"), activa);
    }
}
