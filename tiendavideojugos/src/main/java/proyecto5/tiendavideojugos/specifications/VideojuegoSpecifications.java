package proyecto5.tiendavideojugos.specifications;

import org.springframework.data.jpa.domain.Specification;
import proyecto5.tiendavideojugos.entities.Videojuego;

/** Filtros opcionales para el listado de Videojuego. */
public class VideojuegoSpecifications {

    public static Specification<Videojuego> hasTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) return (root, query, cb) -> cb.conjunction();
        return (root, query, cb) -> cb.like(cb.lower(root.get("titulo")), "%" + titulo.trim().toLowerCase() + "%");
    }

    public static Specification<Videojuego> hasCategoria(Long categoriaId) {
        if (categoriaId == null) return (root, query, cb) -> cb.conjunction();
        return (root, query, cb) -> cb.equal(root.get("categoria").get("id"), categoriaId);
    }
}
