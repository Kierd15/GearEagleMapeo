package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Cuenta;
import co.edu.sena.geareagle.domain.Mecanico;
import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.domain.Servicio;
import co.edu.sena.geareagle.service.dto.CuentaDTO;
import co.edu.sena.geareagle.service.dto.MecanicoDTO;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoDTO;
import co.edu.sena.geareagle.service.dto.ServicioDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Mecanico} and its DTO {@link MecanicoDTO}.
 */
@Mapper(componentModel = "spring")
public interface MecanicoMapper extends EntityMapper<MecanicoDTO, Mecanico> {
    @Mapping(target = "cuenta", source = "cuenta", qualifiedByName = "cuentaPrimerNombre")
    @Mapping(target = "servicios", source = "servicios", qualifiedByName = "servicioNombreServicioSet")
    @Mapping(target = "ordenTrabajos", source = "ordenTrabajos", qualifiedByName = "ordenTrabajoIdSet")
    MecanicoDTO toDto(Mecanico s);

    @Mapping(target = "removeServicio", ignore = true)
    @Mapping(target = "ordenTrabajos", ignore = true)
    @Mapping(target = "removeOrdenTrabajo", ignore = true)
    Mecanico toEntity(MecanicoDTO mecanicoDTO);

    @Named("cuentaPrimerNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "primerNombre", source = "primerNombre")
    CuentaDTO toDtoCuentaPrimerNombre(Cuenta cuenta);

    @Named("servicioNombreServicio")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombreServicio", source = "nombreServicio")
    ServicioDTO toDtoServicioNombreServicio(Servicio servicio);

    @Named("servicioNombreServicioSet")
    default Set<ServicioDTO> toDtoServicioNombreServicioSet(Set<Servicio> servicio) {
        return servicio.stream().map(this::toDtoServicioNombreServicio).collect(Collectors.toSet());
    }

    @Named("ordenTrabajoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OrdenTrabajoDTO toDtoOrdenTrabajoId(OrdenTrabajo ordenTrabajo);

    @Named("ordenTrabajoIdSet")
    default Set<OrdenTrabajoDTO> toDtoOrdenTrabajoIdSet(Set<OrdenTrabajo> ordenTrabajo) {
        return ordenTrabajo.stream().map(this::toDtoOrdenTrabajoId).collect(Collectors.toSet());
    }
}
