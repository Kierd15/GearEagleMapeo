package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.Mecanico;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Mecanico entity.
 *
 * When extending this class, extend MecanicoRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface MecanicoRepository extends MecanicoRepositoryWithBagRelationships, JpaRepository<Mecanico, Long> {
    default Optional<Mecanico> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<Mecanico> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<Mecanico> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select mecanico from Mecanico mecanico left join fetch mecanico.cuenta",
        countQuery = "select count(mecanico) from Mecanico mecanico"
    )
    Page<Mecanico> findAllWithToOneRelationships(Pageable pageable);

    @Query("select mecanico from Mecanico mecanico left join fetch mecanico.cuenta")
    List<Mecanico> findAllWithToOneRelationships();

    @Query("select mecanico from Mecanico mecanico left join fetch mecanico.cuenta where mecanico.id =:id")
    Optional<Mecanico> findOneWithToOneRelationships(@Param("id") Long id);
}
