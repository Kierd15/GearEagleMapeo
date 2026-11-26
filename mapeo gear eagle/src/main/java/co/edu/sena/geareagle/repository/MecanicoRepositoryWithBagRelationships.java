package co.edu.sena.geareagle.repository;

import co.edu.sena.geareagle.domain.Mecanico;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface MecanicoRepositoryWithBagRelationships {
    Optional<Mecanico> fetchBagRelationships(Optional<Mecanico> mecanico);

    List<Mecanico> fetchBagRelationships(List<Mecanico> mecanicos);

    Page<Mecanico> fetchBagRelationships(Page<Mecanico> mecanicos);
}
