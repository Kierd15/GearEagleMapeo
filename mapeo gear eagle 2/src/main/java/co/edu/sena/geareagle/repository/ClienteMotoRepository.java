package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.ClienteMoto;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ClienteMoto entity.
 */
@Repository
public interface ClienteMotoRepository extends JpaRepository<ClienteMoto, Long> {
    default Optional<ClienteMoto> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ClienteMoto> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ClienteMoto> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select clienteMoto from ClienteMoto clienteMoto left join fetch clienteMoto.cliente left join fetch clienteMoto.moto",
        countQuery = "select count(clienteMoto) from ClienteMoto clienteMoto"
    )
    Page<ClienteMoto> findAllWithToOneRelationships(Pageable pageable);

    @Query("select clienteMoto from ClienteMoto clienteMoto left join fetch clienteMoto.cliente left join fetch clienteMoto.moto")
    List<ClienteMoto> findAllWithToOneRelationships();

    @Query(
        "select clienteMoto from ClienteMoto clienteMoto left join fetch clienteMoto.cliente left join fetch clienteMoto.moto where clienteMoto.id =:id"
    )
    Optional<ClienteMoto> findOneWithToOneRelationships(@Param("id") Long id);
}
