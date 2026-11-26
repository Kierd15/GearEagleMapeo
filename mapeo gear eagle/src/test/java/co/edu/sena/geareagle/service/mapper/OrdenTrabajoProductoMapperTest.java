package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.OrdenTrabajoProductoAsserts.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoProductoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrdenTrabajoProductoMapperTest {

    private OrdenTrabajoProductoMapper ordenTrabajoProductoMapper;

    @BeforeEach
    void setUp() {
        ordenTrabajoProductoMapper = new OrdenTrabajoProductoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOrdenTrabajoProductoSample1();
        var actual = ordenTrabajoProductoMapper.toEntity(ordenTrabajoProductoMapper.toDto(expected));
        assertOrdenTrabajoProductoAllPropertiesEquals(expected, actual);
    }
}
