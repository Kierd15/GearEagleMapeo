package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.OrdenTrabajoAsserts.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class OrdenTrabajoMapperTest {

    private OrdenTrabajoMapper ordenTrabajoMapper;

    @BeforeEach
    void setUp() {
        ordenTrabajoMapper = new OrdenTrabajoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getOrdenTrabajoSample1();
        var actual = ordenTrabajoMapper.toEntity(ordenTrabajoMapper.toDto(expected));
        assertOrdenTrabajoAllPropertiesEquals(expected, actual);
    }
}
