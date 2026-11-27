package co.edu.sena.geareagle.service.mapper;

import static co.edu.sena.geareagle.domain.ClienteMotoAsserts.*;
import static co.edu.sena.geareagle.domain.ClienteMotoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClienteMotoMapperTest {

    private ClienteMotoMapper clienteMotoMapper;

    @BeforeEach
    void setUp() {
        clienteMotoMapper = new ClienteMotoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getClienteMotoSample1();
        var actual = clienteMotoMapper.toEntity(clienteMotoMapper.toDto(expected));
        assertClienteMotoAllPropertiesEquals(expected, actual);
    }
}
