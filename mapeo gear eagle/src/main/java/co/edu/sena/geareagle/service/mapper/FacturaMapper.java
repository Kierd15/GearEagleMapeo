package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Factura;
import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.service.dto.FacturaDTO;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Factura} and its DTO {@link FacturaDTO}.
 */
@Mapper(componentModel = "spring")
public interface FacturaMapper extends EntityMapper<FacturaDTO, Factura> {
    @Mapping(target = "ordenTrabajo", source = "ordenTrabajo", qualifiedByName = "ordenTrabajoId")
    FacturaDTO toDto(Factura s);

    @Named("ordenTrabajoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OrdenTrabajoDTO toDtoOrdenTrabajoId(OrdenTrabajo ordenTrabajo);
}
