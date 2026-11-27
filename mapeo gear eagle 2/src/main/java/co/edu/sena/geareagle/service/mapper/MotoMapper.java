package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.service.dto.MotoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Moto} and its DTO {@link MotoDTO}.
 */
@Mapper(componentModel = "spring")
public interface MotoMapper extends EntityMapper<MotoDTO, Moto> {}
