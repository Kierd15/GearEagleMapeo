package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.ServicioAsserts.*;
import static co.edu.sena.geareagle.domain.ServicioTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ServicioMapperTest {

    private ServicioMapper servicioMapper;

    @BeforeEach
    void setUp() {
        servicioMapper = new ServicioMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getServicioSample1();
        var actual = servicioMapper.toEntity(servicioMapper.toDto(expected));
        assertServicioAllPropertiesEquals(expected, actual);
    }
}
