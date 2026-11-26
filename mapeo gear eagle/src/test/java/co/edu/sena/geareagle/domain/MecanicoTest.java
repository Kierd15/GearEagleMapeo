package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.CuentaTestSamples.*;
import static co.edu.sena.geareagle.domain.MecanicoTestSamples.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoTestSamples.*;
import static co.edu.sena.geareagle.domain.ServicioTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MecanicoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Mecanico.class);
        Mecanico mecanico1 = getMecanicoSample1();
        Mecanico mecanico2 = new Mecanico();
        assertThat(mecanico1).isNotEqualTo(mecanico2);

        mecanico2.setId(mecanico1.getId());
        assertThat(mecanico1).isEqualTo(mecanico2);

        mecanico2 = getMecanicoSample2();
        assertThat(mecanico1).isNotEqualTo(mecanico2);
    }

    @Test
    void cuentaTest() {
        Mecanico mecanico = getMecanicoRandomSampleGenerator();
        Cuenta cuentaBack = getCuentaRandomSampleGenerator();

        mecanico.setCuenta(cuentaBack);
        assertThat(mecanico.getCuenta()).isEqualTo(cuentaBack);

        mecanico.cuenta(null);
        assertThat(mecanico.getCuenta()).isNull();
    }

    @Test
    void servicioTest() {
        Mecanico mecanico = getMecanicoRandomSampleGenerator();
        Servicio servicioBack = getServicioRandomSampleGenerator();

        mecanico.addServicio(servicioBack);
        assertThat(mecanico.getServicios()).containsOnly(servicioBack);

        mecanico.removeServicio(servicioBack);
        assertThat(mecanico.getServicios()).doesNotContain(servicioBack);

        mecanico.servicios(new HashSet<>(Set.of(servicioBack)));
        assertThat(mecanico.getServicios()).containsOnly(servicioBack);

        mecanico.setServicios(new HashSet<>());
        assertThat(mecanico.getServicios()).doesNotContain(servicioBack);
    }

    @Test
    void ordenTrabajoTest() {
        Mecanico mecanico = getMecanicoRandomSampleGenerator();
        OrdenTrabajo ordenTrabajoBack = getOrdenTrabajoRandomSampleGenerator();

        mecanico.addOrdenTrabajo(ordenTrabajoBack);
        assertThat(mecanico.getOrdenTrabajos()).containsOnly(ordenTrabajoBack);
        assertThat(ordenTrabajoBack.getMecanicos()).containsOnly(mecanico);

        mecanico.removeOrdenTrabajo(ordenTrabajoBack);
        assertThat(mecanico.getOrdenTrabajos()).doesNotContain(ordenTrabajoBack);
        assertThat(ordenTrabajoBack.getMecanicos()).doesNotContain(mecanico);

        mecanico.ordenTrabajos(new HashSet<>(Set.of(ordenTrabajoBack)));
        assertThat(mecanico.getOrdenTrabajos()).containsOnly(ordenTrabajoBack);
        assertThat(ordenTrabajoBack.getMecanicos()).containsOnly(mecanico);

        mecanico.setOrdenTrabajos(new HashSet<>());
        assertThat(mecanico.getOrdenTrabajos()).doesNotContain(ordenTrabajoBack);
        assertThat(ordenTrabajoBack.getMecanicos()).doesNotContain(mecanico);
    }
}
