package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.OrdenTrabajo;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface OrdenTrabajoRepositoryWithBagRelationships {
    Optional<OrdenTrabajo> fetchBagRelationships(Optional<OrdenTrabajo> ordenTrabajo);

    List<OrdenTrabajo> fetchBagRelationships(List<OrdenTrabajo> ordenTrabajos);

    Page<OrdenTrabajo> fetchBagRelationships(Page<OrdenTrabajo> ordenTrabajos);
}
