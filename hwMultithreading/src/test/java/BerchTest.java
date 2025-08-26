import org.junit.Test;

import java.util.concurrent.Executor;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertThrows;
public class BerchTest {
    @Test
    public void testBerthLoadShipCorrect() {
        Berth breadBerth = new Berth(ShipType.Bread);
        Ship ship = new Ship(Capacity.Medium, ShipType.Bread);
        long startTime = System.currentTimeMillis();
        breadBerth.loadShip(ship);
        long duration = System.currentTimeMillis() - startTime;

        assertTrue(duration >= 5000 && duration < 5500);
    }
    @Test
    public void testBerthLoadShipIncorrect() {
        Berth breadBerth = new Berth(ShipType.Bread);
        Ship bananaShip = new Ship(Capacity.getRandomCapacity(), ShipType.Banana);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> breadBerth.loadShip(bananaShip));

    }
}
