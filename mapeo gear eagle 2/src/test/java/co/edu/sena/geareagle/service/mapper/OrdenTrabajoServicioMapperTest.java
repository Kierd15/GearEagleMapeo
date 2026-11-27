package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.OrdenTrabajoServicioAsserts.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoServicioTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrdenTrabajoServicioMapperTest {

    private OrdenTrabajoServicioMapper ordenTrabajoServicioMapper;

    @BeforeEach
    void setUp() {
        ordenTrabajoServicioMapper = new OrdenTrabajoServicioMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOrdenTrabajoServicioSample1();
        var actual = ordenTrabajoServicioMapper.toEntity(ordenTrabajoServicioMapper.toDto(expected));
        assertOrdenTrabajoServicioAllPropertiesEquals(expected, actual);
    }
}
