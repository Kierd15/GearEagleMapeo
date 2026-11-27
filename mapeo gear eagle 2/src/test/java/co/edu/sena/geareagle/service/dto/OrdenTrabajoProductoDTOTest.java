package co.edu.sena.geareagle.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrdenTrabajoProductoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdenTrabajoProductoDTO.class);
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO1 = new OrdenTrabajoProductoDTO();
        ordenTrabajoProductoDTO1.setId(1L);
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO2 = new OrdenTrabajoProductoDTO();
        assertThat(ordenTrabajoProductoDTO1).isNotEqualTo(ordenTrabajoProductoDTO2);
        ordenTrabajoProductoDTO2.setId(ordenTrabajoProductoDTO1.getId());
        assertThat(ordenTrabajoProductoDTO1).isEqualTo(ordenTrabajoProductoDTO2);
        ordenTrabajoProductoDTO2.setId(2L);
        assertThat(ordenTrabajoProductoDTO1).isNotEqualTo(ordenTrabajoProductoDTO2);
        ordenTrabajoProductoDTO1.setId(null);
        assertThat(ordenTrabajoProductoDTO1).isNotEqualTo(ordenTrabajoProductoDTO2);
    }
}
