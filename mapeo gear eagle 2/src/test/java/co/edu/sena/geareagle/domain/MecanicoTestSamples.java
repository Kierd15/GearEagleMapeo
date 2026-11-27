package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class MecanicoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Mecanico getMecanicoSample1() {
        return new Mecanico().id(1L);
    }

    public static Mecanico getMecanicoSample2() {
        return new Mecanico().id(2L);
    }

    public static Mecanico getMecanicoRandomSampleGenerator() {
        return new Mecanico().id(longCount.incrementAndGet());
    }
}
