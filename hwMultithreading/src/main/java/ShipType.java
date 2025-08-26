import java.util.Random;

public enum ShipType {
    Banana("banana"), Bread("bread"), Clothes("clothes");
    private final String name;
    private static final Random RANDOM = new Random();
    ShipType(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public static ShipType getRandomShipType() {
        return values()[RANDOM.nextInt(values().length)];
    }
}
