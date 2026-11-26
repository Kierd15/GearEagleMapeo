package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.OrdenTrabajoProductoTestSamples.*;
import static co.edu.sena.geareagle.domain.OrdenTrabajoTestSamples.*;
import static co.edu.sena.geareagle.domain.ProductoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class OrdenTrabajoProductoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(OrdenTrabajoProducto.class);
        OrdenTrabajoProducto ordenTrabajoProducto1 = getOrdenTrabajoProductoSample1();
        OrdenTrabajoProducto ordenTrabajoProducto2 = new OrdenTrabajoProducto();
        assertThat(ordenTrabajoProducto1).isNotEqualTo(ordenTrabajoProducto2);

        ordenTrabajoProducto2.setId(ordenTrabajoProducto1.getId());
        assertThat(ordenTrabajoProducto1).isEqualTo(ordenTrabajoProducto2);

        ordenTrabajoProducto2 = getOrdenTrabajoProductoSample2();
        assertThat(ordenTrabajoProducto1).isNotEqualTo(ordenTrabajoProducto2);
    }

    @Test
    void ordenTrabajoTest() {
        OrdenTrabajoProducto ordenTrabajoProducto = getOrdenTrabajoProductoRandomSampleGenerator();
        OrdenTrabajo ordenTrabajoBack = getOrdenTrabajoRandomSampleGenerator();

        ordenTrabajoProducto.setOrdenTrabajo(ordenTrabajoBack);
        assertThat(ordenTrabajoProducto.getOrdenTrabajo()).isEqualTo(ordenTrabajoBack);

        ordenTrabajoProducto.ordenTrabajo(null);
        assertThat(ordenTrabajoProducto.getOrdenTrabajo()).isNull();
    }

    @Test
    void productoTest() {
        OrdenTrabajoProducto ordenTrabajoProducto = getOrdenTrabajoProductoRandomSampleGenerator();
        Producto productoBack = getProductoRandomSampleGenerator();

        ordenTrabajoProducto.setProducto(productoBack);
        assertThat(ordenTrabajoProducto.getProducto()).isEqualTo(productoBack);

        ordenTrabajoProducto.producto(null);
        assertThat(ordenTrabajoProducto.getProducto()).isNull();
    }
}
