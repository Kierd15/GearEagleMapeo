package co.edu.sena.geareagle.domain;

import static co.edu.sena.geareagle.domain.MotoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import co.edu.sena.geareagle.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class MotoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Moto.class);
        Moto moto1 = getMotoSample1();
        Moto moto2 = new Moto();
        assertThat(moto1).isNotEqualTo(moto2);

        moto2.setId(moto1.getId());
        assertThat(moto1).isEqualTo(moto2);

        moto2 = getMotoSample2();
        assertThat(moto1).isNotEqualTo(moto2);
    }
}
