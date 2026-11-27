package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.Mecanico;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

/**
 * Utility repository to load bag relationships based on https://vladmihalcea.com/hibernate-multiplebagfetchexception/
 */
public class MecanicoRepositoryWithBagRelationshipsImpl implements MecanicoRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String MECANICOS_PARAMETER = "mecanicos";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Mecanico> fetchBagRelationships(Optional<Mecanico> mecanico) {
        return mecanico.map(this::fetchServicios);
    }

    @Override
    public Page<Mecanico> fetchBagRelationships(Page<Mecanico> mecanicos) {
        return new PageImpl<>(fetchBagRelationships(mecanicos.getContent()), mecanicos.getPageable(), mecanicos.getTotalElements());
    }

    @Override
    public List<Mecanico> fetchBagRelationships(List<Mecanico> mecanicos) {
        return Optional.of(mecanicos).map(this::fetchServicios).orElse(List.of());
    }

    Mecanico fetchServicios(Mecanico result) {
        return entityManager
            .createQuery(
                "select mecanico from Mecanico mecanico left join fetch mecanico.servicios where mecanico.id = :id",
                Mecanico.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<Mecanico> fetchServicios(List<Mecanico> mecanicos) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, mecanicos.size()).forEach(index -> order.put(mecanicos.get(index).getId(), index));
        List<Mecanico> result = entityManager
            .createQuery(
                "select mecanico from Mecanico mecanico left join fetch mecanico.servicios where mecanico in :mecanicos",
                Mecanico.class
            )
            .setParameter(MECANICOS_PARAMETER, mecanicos)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
