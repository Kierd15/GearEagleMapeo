package co.edu.sena.geareagle.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ServicioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static Servicio getServicioSample1() {
        return new Servicio().id(1L).nombreServicio("nombreServicio1").descripcion("descripcion1").duracionEstimado(1);
    }

    public static Servicio getServicioSample2() {
        return new Servicio().id(2L).nombreServicio("nombreServicio2").descripcion("descripcion2").duracionEstimado(2);
    }

    public static Servicio getServicioRandomSampleGenerator() {
        return new Servicio()
            .id(longCount.incrementAndGet())
            .nombreServicio(UUID.randomUUID().toString())
            .descripcion(UUID.randomUUID().toString())
            .duracionEstimado(intCount.incrementAndGet());
    }
}
