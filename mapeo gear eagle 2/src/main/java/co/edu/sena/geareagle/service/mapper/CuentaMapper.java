package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Cuenta;
import co.edu.sena.geareagle.domain.TipoDocumento;
import co.edu.sena.geareagle.domain.User;
import co.edu.sena.geareagle.service.dto.CuentaDTO;
import co.edu.sena.geareagle.service.dto.TipoDocumentoDTO;
import co.edu.sena.geareagle.service.dto.UserDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Cuenta} and its DTO {@link CuentaDTO}.
 */
@Mapper(componentModel = "spring")
public interface CuentaMapper extends EntityMapper<CuentaDTO, Cuenta> {
    @Mapping(target = "user", source = "user", qualifiedByName = "userLogin")
    @Mapping(target = "tipoDocumento", source = "tipoDocumento", qualifiedByName = "tipoDocumentoNombreDocumento")
    CuentaDTO toDto(Cuenta s);

    @Named("userLogin")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "login", source = "login")
    UserDTO toDtoUserLogin(User user);

    @Named("tipoDocumentoNombreDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombreDocumento", source = "nombreDocumento")
    TipoDocumentoDTO toDtoTipoDocumentoNombreDocumento(TipoDocumento tipoDocumento);
}
