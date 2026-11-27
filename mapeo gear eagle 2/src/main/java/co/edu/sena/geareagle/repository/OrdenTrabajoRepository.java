package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.OrdenTrabajo;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OrdenTrabajo entity.
 *
 * When extending this class, extend OrdenTrabajoRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface OrdenTrabajoRepository extends OrdenTrabajoRepositoryWithBagRelationships, JpaRepository<OrdenTrabajo, Long> {
    default Optional<OrdenTrabajo> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<OrdenTrabajo> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<OrdenTrabajo> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select ordenTrabajo from OrdenTrabajo ordenTrabajo left join fetch ordenTrabajo.cliente left join fetch ordenTrabajo.moto",
        countQuery = "select count(ordenTrabajo) from OrdenTrabajo ordenTrabajo"
    )
    Page<OrdenTrabajo> findAllWithToOneRelationships(Pageable pageable);

    @Query("select ordenTrabajo from OrdenTrabajo ordenTrabajo left join fetch ordenTrabajo.cliente left join fetch ordenTrabajo.moto")
    List<OrdenTrabajo> findAllWithToOneRelationships();

    @Query(
        "select ordenTrabajo from OrdenTrabajo ordenTrabajo left join fetch ordenTrabajo.cliente left join fetch ordenTrabajo.moto where ordenTrabajo.id =:id"
    )
    Optional<OrdenTrabajo> findOneWithToOneRelationships(@Param("id") Long id);
}
