package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.ClienteTestSamples.*;
import static co.edu.sena.geareagle.domain.CuentaTestSamples.*;
import static co.edu.sena.geareagle.domain.MecanicoTestSamples.*;
import static co.edu.sena.geareagle.domain.TipoDocumentoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CuentaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cuenta.class);
        Cuenta cuenta1 = getCuentaSample1();
        Cuenta cuenta2 = new Cuenta();
        assertThat(cuenta1).isNotEqualTo(cuenta2);

        cuenta2.setId(cuenta1.getId());
        assertThat(cuenta1).isEqualTo(cuenta2);

        cuenta2 = getCuentaSample2();
        assertThat(cuenta1).isNotEqualTo(cuenta2);
    }

    @Test
    void tipoDocumentoTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        TipoDocumento tipoDocumentoBack = getTipoDocumentoRandomSampleGenerator();

        cuenta.setTipoDocumento(tipoDocumentoBack);
        assertThat(cuenta.getTipoDocumento()).isEqualTo(tipoDocumentoBack);

        cuenta.tipoDocumento(null);
        assertThat(cuenta.getTipoDocumento()).isNull();
    }

    @Test
    void clienteTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        cuenta.setCliente(clienteBack);
        assertThat(cuenta.getCliente()).isEqualTo(clienteBack);
        assertThat(clienteBack.getCuenta()).isEqualTo(cuenta);

        cuenta.cliente(null);
        assertThat(cuenta.getCliente()).isNull();
        assertThat(clienteBack.getCuenta()).isNull();
    }

    @Test
    void mecanicoTest() {
        Cuenta cuenta = getCuentaRandomSampleGenerator();
        Mecanico mecanicoBack = getMecanicoRandomSampleGenerator();

        cuenta.setMecanico(mecanicoBack);
        assertThat(cuenta.getMecanico()).isEqualTo(mecanicoBack);
        assertThat(mecanicoBack.getCuenta()).isEqualTo(cuenta);

        cuenta.mecanico(null);
        assertThat(cuenta.getMecanico()).isNull();
        assertThat(mecanicoBack.getCuenta()).isNull();
    }
}
