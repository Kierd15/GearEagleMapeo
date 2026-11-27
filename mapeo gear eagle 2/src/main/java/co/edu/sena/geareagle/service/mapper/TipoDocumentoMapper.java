package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.TipoDocumento;
import co.edu.sena.geareagle.service.dto.TipoDocumentoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link TipoDocumento} and its DTO {@link TipoDocumentoDTO}.
 */
@Mapper(componentModel = "spring")
public interface TipoDocumentoMapper extends EntityMapper<TipoDocumentoDTO, TipoDocumento> {}
