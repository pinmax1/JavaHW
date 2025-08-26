import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class TunnelTest {

    @Test
    public void testShipsPassingThroughTunnel() throws InterruptedException {
        Tunnel tunnel = new Tunnel();
        int numberOfShips = 11;

        Thread[] shipThreads = new Thread[numberOfShips];
        for (int i = 0; i < numberOfShips; i++) {
            Ship ship = new Ship(Capacity.Small, ShipType.Bread);
            shipThreads[i] = new Thread(() -> {
                try {
                    tunnel.passThroughTunnel(ship);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            });
        }

        long startTime = System.currentTimeMillis();

        for (Thread thread : shipThreads) {
            thread.start();
        }

        for (Thread thread : shipThreads) {
            thread.join();
        }

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        System.out.println("All ships passed through the tunnel in " + duration + " milliseconds.");

        assertTrue(duration >= 3000);
    }
}
