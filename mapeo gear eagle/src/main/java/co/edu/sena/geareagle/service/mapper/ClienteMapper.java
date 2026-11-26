package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Cliente;
import co.edu.sena.geareagle.domain.Cuenta;
import co.edu.sena.geareagle.service.dto.ClienteDTO;
import co.edu.sena.geareagle.service.dto.CuentaDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Cliente} and its DTO {@link ClienteDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClienteMapper extends EntityMapper<ClienteDTO, Cliente> {
    @Mapping(target = "cuenta", source = "cuenta", qualifiedByName = "cuentaPrimerNombre")
    ClienteDTO toDto(Cliente s);

    @Named("cuentaPrimerNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "primerNombre", source = "primerNombre")
    CuentaDTO toDtoCuentaPrimerNombre(Cuenta cuenta);
}
