package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class ClienteMotoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static ClienteMoto getClienteMotoSample1() {
        return new ClienteMoto().id(1L);
    }

    public static ClienteMoto getClienteMotoSample2() {
        return new ClienteMoto().id(2L);
    }

    public static ClienteMoto getClienteMotoRandomSampleGenerator() {
        return new ClienteMoto().id(longCount.incrementAndGet());
    }
}
