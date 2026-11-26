package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.MecanicoAsserts.*;
import static co.edu.sena.geareagle.domain.MecanicoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MecanicoMapperTest {

    private MecanicoMapper mecanicoMapper;

    @BeforeEach
    void setUp() {
        mecanicoMapper = new MecanicoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMecanicoSample1();
        var actual = mecanicoMapper.toEntity(mecanicoMapper.toDto(expected));
        assertMecanicoAllPropertiesEquals(expected, actual);
    }
}
