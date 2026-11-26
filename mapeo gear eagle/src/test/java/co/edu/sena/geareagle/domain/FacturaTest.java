package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.FacturaTestSamples.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class FacturaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Factura.class);
        Factura factura1 = getFacturaSample1();
        Factura factura2 = new Factura();
        assertThat(factura1).isNotEqualTo(factura2);

        factura2.setId(factura1.getId());
        assertThat(factura1).isEqualTo(factura2);

        factura2 = getFacturaSample2();
        assertThat(factura1).isNotEqualTo(factura2);
    }

    @Test
    void ordenTrabajoTest() {
        Factura factura = getFacturaRandomSampleGenerator();
        OrdenTrabajo ordenTrabajoBack = getOrdenTrabajoRandomSampleGenerator();

        factura.setOrdenTrabajo(ordenTrabajoBack);
        assertThat(factura.getOrdenTrabajo()).isEqualTo(ordenTrabajoBack);

        factura.ordenTrabajo(null);
        assertThat(factura.getOrdenTrabajo()).isNull();
    }
}
