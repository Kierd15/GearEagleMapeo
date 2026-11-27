package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ClienteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static Cliente getClienteSample1() {
        return new Cliente().id(1L).nombre("nombre1").direccion("direccion1").totalPuntos(1);
    }

    public static Cliente getClienteSample2() {
        return new Cliente().id(2L).nombre("nombre2").direccion("direccion2").totalPuntos(2);
    }

    public static Cliente getClienteRandomSampleGenerator() {
        return new Cliente()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .direccion(UUID.randomUUID().toString())
            .totalPuntos(intCount.incrementAndGet());
    }
}
