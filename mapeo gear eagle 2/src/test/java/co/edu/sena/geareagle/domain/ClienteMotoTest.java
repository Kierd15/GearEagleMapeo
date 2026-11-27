package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.ClienteMotoTestSamples.*;
import static co.edu.sena.geareagle.domain.ClienteTestSamples.*;
import static co.edu.sena.geareagle.domain.MotoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ClienteMotoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ClienteMoto.class);
        ClienteMoto clienteMoto1 = getClienteMotoSample1();
        ClienteMoto clienteMoto2 = new ClienteMoto();
        assertThat(clienteMoto1).isNotEqualTo(clienteMoto2);

        clienteMoto2.setId(clienteMoto1.getId());
        assertThat(clienteMoto1).isEqualTo(clienteMoto2);

        clienteMoto2 = getClienteMotoSample2();
        assertThat(clienteMoto1).isNotEqualTo(clienteMoto2);
    }

    @Test
    void clienteTest() {
        ClienteMoto clienteMoto = getClienteMotoRandomSampleGenerator();
        Cliente clienteBack = getClienteRandomSampleGenerator();

        clienteMoto.setCliente(clienteBack);
        assertThat(clienteMoto.getCliente()).isEqualTo(clienteBack);

        clienteMoto.cliente(null);
        assertThat(clienteMoto.getCliente()).isNull();
    }

    @Test
    void motoTest() {
        ClienteMoto clienteMoto = getClienteMotoRandomSampleGenerator();
        Moto motoBack = getMotoRandomSampleGenerator();

        clienteMoto.setMoto(motoBack);
        assertThat(clienteMoto.getMoto()).isEqualTo(motoBack);

        clienteMoto.moto(null);
        assertThat(clienteMoto.getMoto()).isNull();
    }
}
