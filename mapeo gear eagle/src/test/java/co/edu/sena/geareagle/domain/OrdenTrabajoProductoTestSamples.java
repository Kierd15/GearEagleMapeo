package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class OrdenTrabajoProductoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static OrdenTrabajoProducto getOrdenTrabajoProductoSample1() {
        return new OrdenTrabajoProducto().id(1L).cantidad(1);
    }

    public static OrdenTrabajoProducto getOrdenTrabajoProductoSample2() {
        return new OrdenTrabajoProducto().id(2L).cantidad(2);
    }

    public static OrdenTrabajoProducto getOrdenTrabajoProductoRandomSampleGenerator() {
        return new OrdenTrabajoProducto().id(longCount.incrementAndGet()).cantidad(intCount.incrementAndGet());
    }
}
