import java.util.Random;

public enum Capacity {
    Small(10), Medium(50), Large(100);
    private final int capacity;
    private static final Random RANDOM = new Random();
    Capacity(int capacity) {
        this.capacity = capacity;
    }
    public int getCapacity() {
        return capacity;
    }

    public static Capacity getRandomCapacity() {
        return values()[RANDOM.nextInt(values().length)];
    }
}
