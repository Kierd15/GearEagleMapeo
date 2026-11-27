package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.OrdenTrabajoProducto;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OrdenTrabajoProducto entity.
 */
@Repository
public interface OrdenTrabajoProductoRepository extends JpaRepository<OrdenTrabajoProducto, Long> {
    default Optional<OrdenTrabajoProducto> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OrdenTrabajoProducto> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OrdenTrabajoProducto> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select ordenTrabajoProducto from OrdenTrabajoProducto ordenTrabajoProducto left join fetch ordenTrabajoProducto.producto",
        countQuery = "select count(ordenTrabajoProducto) from OrdenTrabajoProducto ordenTrabajoProducto"
    )
    Page<OrdenTrabajoProducto> findAllWithToOneRelationships(Pageable pageable);

    @Query("select ordenTrabajoProducto from OrdenTrabajoProducto ordenTrabajoProducto left join fetch ordenTrabajoProducto.producto")
    List<OrdenTrabajoProducto> findAllWithToOneRelationships();

    @Query(
        "select ordenTrabajoProducto from OrdenTrabajoProducto ordenTrabajoProducto left join fetch ordenTrabajoProducto.producto where ordenTrabajoProducto.id =:id"
    )
    Optional<OrdenTrabajoProducto> findOneWithToOneRelationships(@Param("id") Long id);
}
