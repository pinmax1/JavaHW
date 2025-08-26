import java.util.concurrent.Semaphore;

public class Tunnel {
    private static final int MAX_SHIPS = 5;
    private final Semaphore semaphore = new Semaphore(MAX_SHIPS);

    public void passThroughTunnel(Ship ship) throws InterruptedException {
        semaphore.acquire();
        try {
            ship.run();
        } finally {
            semaphore.release();
        }
    }
}
