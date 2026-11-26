package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class FacturaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Factura getFacturaSample1() {
        return new Factura().id(1L).numeroFactura("numeroFactura1");
    }

    public static Factura getFacturaSample2() {
        return new Factura().id(2L).numeroFactura("numeroFactura2");
    }

    public static Factura getFacturaRandomSampleGenerator() {
        return new Factura().id(longCount.incrementAndGet()).numeroFactura(UUID.randomUUID().toString());
    }
}
