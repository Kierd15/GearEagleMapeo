package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.MecanicoTestSamples.*;
import static co.edu.sena.geareagle.domain.ServicioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ServicioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Servicio.class);
        Servicio servicio1 = getServicioSample1();
        Servicio servicio2 = new Servicio();
        assertThat(servicio1).isNotEqualTo(servicio2);

        servicio2.setId(servicio1.getId());
        assertThat(servicio1).isEqualTo(servicio2);

        servicio2 = getServicioSample2();
        assertThat(servicio1).isNotEqualTo(servicio2);
    }

    @Test
    void mecanicoTest() {
        Servicio servicio = getServicioRandomSampleGenerator();
        Mecanico mecanicoBack = getMecanicoRandomSampleGenerator();

        servicio.addMecanico(mecanicoBack);
        assertThat(servicio.getMecanicos()).containsOnly(mecanicoBack);
        assertThat(mecanicoBack.getServicios()).containsOnly(servicio);

        servicio.removeMecanico(mecanicoBack);
        assertThat(servicio.getMecanicos()).doesNotContain(mecanicoBack);
        assertThat(mecanicoBack.getServicios()).doesNotContain(servicio);

        servicio.mecanicos(new HashSet<>(Set.of(mecanicoBack)));
        assertThat(servicio.getMecanicos()).containsOnly(mecanicoBack);
        assertThat(mecanicoBack.getServicios()).containsOnly(servicio);

        servicio.setMecanicos(new HashSet<>());
        assertThat(servicio.getMecanicos()).doesNotContain(mecanicoBack);
        assertThat(mecanicoBack.getServicios()).doesNotContain(servicio);
    }
}
