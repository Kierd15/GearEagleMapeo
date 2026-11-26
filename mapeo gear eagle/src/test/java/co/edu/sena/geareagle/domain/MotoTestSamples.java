package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MotoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Moto getMotoSample1() {
        return new Moto().id(1L).placa("placa1").marca("marca1").modelo("modelo1");
    }

    public static Moto getMotoSample2() {
        return new Moto().id(2L).placa("placa2").marca("marca2").modelo("modelo2");
    }

    public static Moto getMotoRandomSampleGenerator() {
        return new Moto()
            .id(longCount.incrementAndGet())
            .placa(UUID.randomUUID().toString())
            .marca(UUID.randomUUID().toString())
            .modelo(UUID.randomUUID().toString());
    }
}
