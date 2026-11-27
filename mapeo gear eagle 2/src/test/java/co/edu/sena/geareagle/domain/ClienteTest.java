package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.ClienteTestSamples.*;
import static co.edu.sena.geareagle.domain.CuentaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClienteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cliente.class);
        Cliente cliente1 = getClienteSample1();
        Cliente cliente2 = new Cliente();
        assertThat(cliente1).isNotEqualTo(cliente2);

        cliente2.setId(cliente1.getId());
        assertThat(cliente1).isEqualTo(cliente2);

        cliente2 = getClienteSample2();
        assertThat(cliente1).isNotEqualTo(cliente2);
    }

    @Test
    void cuentaTest() {
        Cliente cliente = getClienteRandomSampleGenerator();
        Cuenta cuentaBack = getCuentaRandomSampleGenerator();

        cliente.setCuenta(cuentaBack);
        assertThat(cliente.getCuenta()).isEqualTo(cuentaBack);

        cliente.cuenta(null);
        assertThat(cliente.getCuenta()).isNull();
    }
}
