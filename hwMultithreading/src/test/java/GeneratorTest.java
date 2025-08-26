import org.junit.After;
import org.junit.Test;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

import static org.junit.Assert.assertEquals;

public class GeneratorTest {

    private final Tunnel tunnel = new Tunnel();


    @Test
    public void testShipGenerationAndPassingThroughTunnel() throws InterruptedException {
        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(6);
        Generator generator = new Generator(tunnel, executor);

        for (int i = 0; i < 6; i++) {
            generator.generateShip(Capacity.getRandomCapacity(), ShipType.getRandomShipType());
        }

        Thread.sleep(3000);

        assertEquals(0, executor.getActiveCount());
    }
}
