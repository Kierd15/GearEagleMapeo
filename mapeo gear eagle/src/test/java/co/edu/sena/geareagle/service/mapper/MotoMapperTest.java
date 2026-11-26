package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.MotoAsserts.*;
import static co.edu.sena.geareagle.domain.MotoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MotoMapperTest {

    private MotoMapper motoMapper;

    @BeforeEach
    void setUp() {
        motoMapper = new MotoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMotoSample1();
        var actual = motoMapper.toEntity(motoMapper.toDto(expected));
        assertMotoAllPropertiesEquals(expected, actual);
    }
}
