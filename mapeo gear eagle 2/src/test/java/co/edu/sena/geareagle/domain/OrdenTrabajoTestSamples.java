package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class OrdenTrabajoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static OrdenTrabajo getOrdenTrabajoSample1() {
        return new OrdenTrabajo().id(1L);
    }

    public static OrdenTrabajo getOrdenTrabajoSample2() {
        return new OrdenTrabajo().id(2L);
    }

    public static OrdenTrabajo getOrdenTrabajoRandomSampleGenerator() {
        return new OrdenTrabajo().id(longCount.incrementAndGet());
    }
}
