import java.util.Random;

public class Dice {
    private final int sides;
    private final Random random;

    public Dice(int sides) {
        this.sides = sides;
        this.random = new Random();
    }

    // Returns 1 to sides
    public int roll() {
        return random.nextInt(sides) + 1;
    }
}