package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.OrdenTrabajo;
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
public class OrdenTrabajoRepositoryWithBagRelationshipsImpl implements OrdenTrabajoRepositoryWithBagRelationships {

    private static final String ID_PARAMETER = "id";
    private static final String ORDENTRABAJOS_PARAMETER = "ordenTrabajos";

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<OrdenTrabajo> fetchBagRelationships(Optional<OrdenTrabajo> ordenTrabajo) {
        return ordenTrabajo.map(this::fetchMecanicos);
    }

    @Override
    public Page<OrdenTrabajo> fetchBagRelationships(Page<OrdenTrabajo> ordenTrabajos) {
        return new PageImpl<>(
            fetchBagRelationships(ordenTrabajos.getContent()),
            ordenTrabajos.getPageable(),
            ordenTrabajos.getTotalElements()
        );
    }

    @Override
    public List<OrdenTrabajo> fetchBagRelationships(List<OrdenTrabajo> ordenTrabajos) {
        return Optional.of(ordenTrabajos).map(this::fetchMecanicos).orElse(List.of());
    }

    OrdenTrabajo fetchMecanicos(OrdenTrabajo result) {
        return entityManager
            .createQuery(
                "select ordenTrabajo from OrdenTrabajo ordenTrabajo left join fetch ordenTrabajo.mecanicos where ordenTrabajo.id = :id",
                OrdenTrabajo.class
            )
            .setParameter(ID_PARAMETER, result.getId())
            .getSingleResult();
    }

    List<OrdenTrabajo> fetchMecanicos(List<OrdenTrabajo> ordenTrabajos) {
        HashMap<Object, Integer> order = new HashMap<>();
        IntStream.range(0, ordenTrabajos.size()).forEach(index -> order.put(ordenTrabajos.get(index).getId(), index));
        List<OrdenTrabajo> result = entityManager
            .createQuery(
                "select ordenTrabajo from OrdenTrabajo ordenTrabajo left join fetch ordenTrabajo.mecanicos where ordenTrabajo in :ordenTrabajos",
                OrdenTrabajo.class
            )
            .setParameter(ORDENTRABAJOS_PARAMETER, ordenTrabajos)
            .getResultList();
        result.sort((o1, o2) -> Integer.compare(order.get(o1.getId()), order.get(o2.getId())));
        return result;
    }
}
