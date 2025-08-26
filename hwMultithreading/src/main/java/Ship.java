public class Ship implements Runnable{
    Capacity capacity;
    ShipType shipType;

    public Ship(Capacity capacity, ShipType shipType) {
        this.capacity = capacity;
        this.shipType = shipType;
    }
    public Capacity getCapacity() {
        return capacity;
    }
    public ShipType getShipType() {
        return shipType;
    }
    public void run() {
        try{
            Thread.sleep(1000);
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
