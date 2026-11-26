package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Mecanico;
import co.edu.sena.geareagle.domain.Servicio;
import co.edu.sena.geareagle.service.dto.MecanicoDTO;
import co.edu.sena.geareagle.service.dto.ServicioDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Servicio} and its DTO {@link ServicioDTO}.
 */
@Mapper(componentModel = "spring")
public interface ServicioMapper extends EntityMapper<ServicioDTO, Servicio> {
    @Mapping(target = "mecanicos", source = "mecanicos", qualifiedByName = "mecanicoIdSet")
    ServicioDTO toDto(Servicio s);

    @Mapping(target = "mecanicos", ignore = true)
    @Mapping(target = "removeMecanico", ignore = true)
    Servicio toEntity(ServicioDTO servicioDTO);

    @Named("mecanicoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    MecanicoDTO toDtoMecanicoId(Mecanico mecanico);

    @Named("mecanicoIdSet")
    default Set<MecanicoDTO> toDtoMecanicoIdSet(Set<Mecanico> mecanico) {
        return mecanico.stream().map(this::toDtoMecanicoId).collect(Collectors.toSet());
    }
}
