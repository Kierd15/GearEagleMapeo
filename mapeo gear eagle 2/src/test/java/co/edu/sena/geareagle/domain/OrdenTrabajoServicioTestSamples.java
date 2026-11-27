package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class OrdenTrabajoServicioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static OrdenTrabajoServicio getOrdenTrabajoServicioSample1() {
        return new OrdenTrabajoServicio().id(1L).cantidad(1);
    }

    public static OrdenTrabajoServicio getOrdenTrabajoServicioSample2() {
        return new OrdenTrabajoServicio().id(2L).cantidad(2);
    }

    public static OrdenTrabajoServicio getOrdenTrabajoServicioRandomSampleGenerator() {
        return new OrdenTrabajoServicio().id(longCount.incrementAndGet()).cantidad(intCount.incrementAndGet());
    }
}
