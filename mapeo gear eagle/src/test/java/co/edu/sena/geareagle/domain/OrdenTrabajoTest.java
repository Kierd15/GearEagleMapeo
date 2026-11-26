package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.ClienteTestSamples.*;
import static co.edu.sena.geareagle.domain.FacturaTestSamples.*;
import static co.edu.sena.geareagle.domain.MecanicoTestSamples.*;
import static co.edu.sena.geareagle.domain.MotoTestSamples.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class OrdenTrabajoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdenTrabajo.class);
        OrdenTrabajo ordenTrabajo1 = getOrdenTrabajoSample1();
        OrdenTrabajo ordenTrabajo2 = new OrdenTrabajo();
        assertThat(ordenTrabajo1).isNotEqualTo(ordenTrabajo2);

        ordenTrabajo2.setId(ordenTrabajo1.getId());
        assertThat(ordenTrabajo1).isEqualTo(ordenTrabajo2);

        ordenTrabajo2 = getOrdenTrabajoSample2();
        assertThat(ordenTrabajo1).isNotEqualTo(ordenTrabajo2);
    }

    @Test
    void clienteTest() {
        OrdenTrabajo ordenTrabajo = getOrdenTrabajoRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        ordenTrabajo.setCliente(clienteBack);
        assertThat(ordenTrabajo.getCliente()).isEqualTo(clienteBack);

        ordenTrabajo.cliente(null);
        assertThat(ordenTrabajo.getCliente()).isNull();
    }

    @Test
    void motoTest() {
        OrdenTrabajo ordenTrabajo = getOrdenTrabajoRandomSampleGenerator();
        Moto motoBack = getMotoRandomSampleGenerator();

        ordenTrabajo.setMoto(motoBack);
        assertThat(ordenTrabajo.getMoto()).isEqualTo(motoBack);

        ordenTrabajo.moto(null);
        assertThat(ordenTrabajo.getMoto()).isNull();
    }

    @Test
    void mecanicoTest() {
        OrdenTrabajo ordenTrabajo = getOrdenTrabajoRandomSampleGenerator();
        Mecanico mecanicoBack = getMecanicoRandomSampleGenerator();

        ordenTrabajo.addMecanico(mecanicoBack);
        assertThat(ordenTrabajo.getMecanicos()).containsOnly(mecanicoBack);

        ordenTrabajo.removeMecanico(mecanicoBack);
        assertThat(ordenTrabajo.getMecanicos()).doesNotContain(mecanicoBack);

        ordenTrabajo.mecanicos(new HashSet<>(Set.of(mecanicoBack)));
        assertThat(ordenTrabajo.getMecanicos()).containsOnly(mecanicoBack);

        ordenTrabajo.setMecanicos(new HashSet<>());
        assertThat(ordenTrabajo.getMecanicos()).doesNotContain(mecanicoBack);
    }

    @Test
    void facturaTest() {
        OrdenTrabajo ordenTrabajo = getOrdenTrabajoRandomSampleGenerator();
        Factura facturaBack = getFacturaRandomSampleGenerator();

        ordenTrabajo.setFactura(facturaBack);
        assertThat(ordenTrabajo.getFactura()).isEqualTo(facturaBack);
        assertThat(facturaBack.getOrdenTrabajo()).isEqualTo(ordenTrabajo);

        ordenTrabajo.factura(null);
        assertThat(ordenTrabajo.getFactura()).isNull();
        assertThat(facturaBack.getOrdenTrabajo()).isNull();
    }
}
