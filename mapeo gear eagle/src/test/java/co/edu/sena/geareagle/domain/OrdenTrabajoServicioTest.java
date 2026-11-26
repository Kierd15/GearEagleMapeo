package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.OrdenTrabajoServicioTestSamples.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoTestSamples.*;
import static co.edu.sena.geareagle.domain.ServicioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrdenTrabajoServicioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdenTrabajoServicio.class);
        OrdenTrabajoServicio ordenTrabajoServicio1 = getOrdenTrabajoServicioSample1();
        OrdenTrabajoServicio ordenTrabajoServicio2 = new OrdenTrabajoServicio();
        assertThat(ordenTrabajoServicio1).isNotEqualTo(ordenTrabajoServicio2);

        ordenTrabajoServicio2.setId(ordenTrabajoServicio1.getId());
        assertThat(ordenTrabajoServicio1).isEqualTo(ordenTrabajoServicio2);

        ordenTrabajoServicio2 = getOrdenTrabajoServicioSample2();
        assertThat(ordenTrabajoServicio1).isNotEqualTo(ordenTrabajoServicio2);
    }

    @Test
    void ordenTrabajoTest() {
        OrdenTrabajoServicio ordenTrabajoServicio = getOrdenTrabajoServicioRandomSampleGenerator();
        OrdenTrabajo ordenTrabajoBack = getOrdenTrabajoRandomSampleGenerator();

        ordenTrabajoServicio.setOrdenTrabajo(ordenTrabajoBack);
        assertThat(ordenTrabajoServicio.getOrdenTrabajo()).isEqualTo(ordenTrabajoBack);

        ordenTrabajoServicio.ordenTrabajo(null);
        assertThat(ordenTrabajoServicio.getOrdenTrabajo()).isNull();
    }

    @Test
    void servicioTest() {
        OrdenTrabajoServicio ordenTrabajoServicio = getOrdenTrabajoServicioRandomSampleGenerator();
        Servicio servicioBack = getServicioRandomSampleGenerator();

        ordenTrabajoServicio.setServicio(servicioBack);
        assertThat(ordenTrabajoServicio.getServicio()).isEqualTo(servicioBack);

        ordenTrabajoServicio.servicio(null);
        assertThat(ordenTrabajoServicio.getServicio()).isNull();
    }
}
