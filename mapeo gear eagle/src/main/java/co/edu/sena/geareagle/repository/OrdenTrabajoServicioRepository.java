package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.OrdenTrabajoServicio;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OrdenTrabajoServicio entity.
 */
@Repository
public interface OrdenTrabajoServicioRepository extends JpaRepository<OrdenTrabajoServicio, Long> {
    default Optional<OrdenTrabajoServicio> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OrdenTrabajoServicio> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OrdenTrabajoServicio> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select ordenTrabajoServicio from OrdenTrabajoServicio ordenTrabajoServicio left join fetch ordenTrabajoServicio.servicio",
        countQuery = "select count(ordenTrabajoServicio) from OrdenTrabajoServicio ordenTrabajoServicio"
    )
    Page<OrdenTrabajoServicio> findAllWithToOneRelationships(Pageable pageable);

    @Query("select ordenTrabajoServicio from OrdenTrabajoServicio ordenTrabajoServicio left join fetch ordenTrabajoServicio.servicio")
    List<OrdenTrabajoServicio> findAllWithToOneRelationships();

    @Query(
        "select ordenTrabajoServicio from OrdenTrabajoServicio ordenTrabajoServicio left join fetch ordenTrabajoServicio.servicio where ordenTrabajoServicio.id =:id"
    )
    Optional<OrdenTrabajoServicio> findOneWithToOneRelationships(@Param("id") Long id);
}
