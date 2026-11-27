package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Cliente;
import co.edu.sena.geareagle.domain.ClienteMoto;
import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.service.dto.ClienteDTO;
import co.edu.sena.geareagle.service.dto.ClienteMotoDTO;
import co.edu.sena.geareagle.service.dto.MotoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ClienteMoto} and its DTO {@link ClienteMotoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ClienteMotoMapper extends EntityMapper<ClienteMotoDTO, ClienteMoto> {
    @Mapping(target = "cliente", source = "cliente", qualifiedByName = "clienteNombre")
    @Mapping(target = "moto", source = "moto", qualifiedByName = "motoPlaca")
    ClienteMotoDTO toDto(ClienteMoto s);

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
}
