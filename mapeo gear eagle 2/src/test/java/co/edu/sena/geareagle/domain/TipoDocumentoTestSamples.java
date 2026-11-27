package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class TipoDocumentoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static TipoDocumento getTipoDocumentoSample1() {
        return new TipoDocumento().id(1L).nombreDocumento("nombreDocumento1").sigla("sigla1");
    }

    public static TipoDocumento getTipoDocumentoSample2() {
        return new TipoDocumento().id(2L).nombreDocumento("nombreDocumento2").sigla("sigla2");
    }

    public static TipoDocumento getTipoDocumentoRandomSampleGenerator() {
        return new TipoDocumento()
            .id(longCount.incrementAndGet())
            .nombreDocumento(UUID.randomUUID().toString())
            .sigla(UUID.randomUUID().toString());
    }
}
