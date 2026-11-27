package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.domain.OrdenTrabajoProducto;
import co.edu.sena.geareagle.domain.Producto;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoDTO;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoProductoDTO;
import co.edu.sena.geareagle.service.dto.ProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OrdenTrabajoProducto} and its DTO {@link OrdenTrabajoProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface OrdenTrabajoProductoMapper extends EntityMapper<OrdenTrabajoProductoDTO, OrdenTrabajoProducto> {
    @Mapping(target = "ordenTrabajo", source = "ordenTrabajo", qualifiedByName = "ordenTrabajoId")
    @Mapping(target = "producto", source = "producto", qualifiedByName = "productoNombreProducto")
    OrdenTrabajoProductoDTO toDto(OrdenTrabajoProducto s);

    @Named("ordenTrabajoId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    OrdenTrabajoDTO toDtoOrdenTrabajoId(OrdenTrabajo ordenTrabajo);

    @Named("productoNombreProducto")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombreProducto", source = "nombreProducto")
    ProductoDTO toDtoProductoNombreProducto(Producto producto);
}
