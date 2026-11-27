package co.edu.sena.geareagle.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MotoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MotoDTO.class);
        MotoDTO motoDTO1 = new MotoDTO();
        motoDTO1.setId(1L);
        MotoDTO motoDTO2 = new MotoDTO();
        assertThat(motoDTO1).isNotEqualTo(motoDTO2);
        motoDTO2.setId(motoDTO1.getId());
        assertThat(motoDTO1).isEqualTo(motoDTO2);
        motoDTO2.setId(2L);
        assertThat(motoDTO1).isNotEqualTo(motoDTO2);
        motoDTO1.setId(null);
        assertThat(motoDTO1).isNotEqualTo(motoDTO2);
    }
}
