import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;

public class Generator {
    private final ExecutorService executor;
    private final Tunnel tunnel;


    public Generator(Tunnel tunnel, ExecutorService executor) {
        this.tunnel = tunnel;
        this.executor = executor;
    }

    public Ship generateShip(Capacity capacity, ShipType type) {
        Ship ship = new Ship(capacity, type);
        executor.submit(() -> {
            try {
                tunnel.passThroughTunnel(ship);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        return ship;
    }

    public void shutdown() {
        executor.shutdown();
    }
}
