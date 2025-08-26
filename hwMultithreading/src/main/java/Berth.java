public class Berth {
    private final ShipType type;

    public Berth(ShipType type) {
        this.type = type;
    }

    public synchronized void loadShip(Ship ship) {
        if (ship.getShipType() != type) {
            throw new IllegalArgumentException("This berth only loads " + type);
        }

        Capacity capacity = ship.getCapacity();
        int capacityNum = capacity.getCapacity();

        while (capacityNum > 0) {
            try {
                Thread.sleep(1000); // Load 10 units per second
                capacityNum -= 10;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Ship fully loaded at berth " + type);
    }
}
