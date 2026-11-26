package co.edu.sena.geareagle.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrdenTrabajoServicioDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdenTrabajoServicioDTO.class);
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO1 = new OrdenTrabajoServicioDTO();
        ordenTrabajoServicioDTO1.setId(1L);
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO2 = new OrdenTrabajoServicioDTO();
        assertThat(ordenTrabajoServicioDTO1).isNotEqualTo(ordenTrabajoServicioDTO2);
        ordenTrabajoServicioDTO2.setId(ordenTrabajoServicioDTO1.getId());
        assertThat(ordenTrabajoServicioDTO1).isEqualTo(ordenTrabajoServicioDTO2);
        ordenTrabajoServicioDTO2.setId(2L);
        assertThat(ordenTrabajoServicioDTO1).isNotEqualTo(ordenTrabajoServicioDTO2);
        ordenTrabajoServicioDTO1.setId(null);
        assertThat(ordenTrabajoServicioDTO1).isNotEqualTo(ordenTrabajoServicioDTO2);
    }
}
