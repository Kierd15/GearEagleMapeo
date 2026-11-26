package co.edu.sena.geareagle.service.mapper;

import co.edu.sena.geareagle.domain.Producto;
import co.edu.sena.geareagle.service.dto.ProductoDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Producto} and its DTO {@link ProductoDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProductoMapper extends EntityMapper<ProductoDTO, Producto> {}
