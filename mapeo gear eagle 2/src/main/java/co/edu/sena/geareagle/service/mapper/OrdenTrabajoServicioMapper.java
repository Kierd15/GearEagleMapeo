package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.domain.OrdenTrabajoServicio;
import co.edu.sena.geareagle.domain.Servicio;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoDTO;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoServicioDTO;
import co.edu.sena.geareagle.service.dto.ServicioDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OrdenTrabajoServicio} and its DTO {@link OrdenTrabajoServicioDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrdenTrabajoServicioMapper extends EntityMapper<OrdenTrabajoServicioDTO, OrdenTrabajoServicio> {
    @Mapping(target = "ordenTrabajo", source = "ordenTrabajo", qualifiedByName = "ordenTrabajoId")
    @Mapping(target = "servicio", source = "servicio", qualifiedByName = "servicioNombreServicio")
    OrdenTrabajoServicioDTO toDto(OrdenTrabajoServicio s);

    @Named("ordenTrabajoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OrdenTrabajoDTO toDtoOrdenTrabajoId(OrdenTrabajo ordenTrabajo);

    @Named("servicioNombreServicio")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombreServicio", source = "nombreServicio")
    ServicioDTO toDtoServicioNombreServicio(Servicio servicio);
}
