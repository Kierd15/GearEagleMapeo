package co.edu.sena.geareagle.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClienteMotoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClienteMotoDTO.class);
        ClienteMotoDTO clienteMotoDTO1 = new ClienteMotoDTO();
        clienteMotoDTO1.setId(1L);
        ClienteMotoDTO clienteMotoDTO2 = new ClienteMotoDTO();
        assertThat(clienteMotoDTO1).isNotEqualTo(clienteMotoDTO2);
        clienteMotoDTO2.setId(clienteMotoDTO1.getId());
        assertThat(clienteMotoDTO1).isEqualTo(clienteMotoDTO2);
        clienteMotoDTO2.setId(2L);
        assertThat(clienteMotoDTO1).isNotEqualTo(clienteMotoDTO2);
        clienteMotoDTO1.setId(null);
        assertThat(clienteMotoDTO1).isNotEqualTo(clienteMotoDTO2);
    }
}
