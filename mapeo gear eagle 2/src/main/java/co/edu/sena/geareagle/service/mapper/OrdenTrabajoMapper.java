package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Cliente;
import co.edu.sena.geareagle.domain.Mecanico;
import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.service.dto.ClienteDTO;
import co.edu.sena.geareagle.service.dto.MecanicoDTO;
import co.edu.sena.geareagle.service.dto.MotoDTO;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OrdenTrabajo} and its DTO {@link OrdenTrabajoDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrdenTrabajoMapper extends EntityMapper<OrdenTrabajoDTO, OrdenTrabajo> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNombre")
    @Mapping(target = "moto", source = "moto", qualifiedByName = "motoPlaca")
    @Mapping(target = "mecanicos", source = "mecanicos", qualifiedByName = "mecanicoIdSet")
    OrdenTrabajoDTO toDto(OrdenTrabajo s);

    @Mapping(target = "removeMecanico", ignore = true)
    OrdenTrabajo toEntity(OrdenTrabajoDTO ordenTrabajoDTO);

    @Named("clienteNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    ClienteDTO toDtoClienteNombre(Cliente cliente);

    @Named("motoPlaca")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "placa", source = "placa")
    MotoDTO toDtoMotoPlaca(Moto moto);

    @Named("mecanicoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MecanicoDTO toDtoMecanicoId(Mecanico mecanico);

    @Named("mecanicoIdSet")
    default Set<MecanicoDTO> toDtoMecanicoIdSet(Set<Mecanico> mecanico) {
        return mecanico.stream().map(this::toDtoMecanicoId).collect(Collectors.toSet());
    }
}
