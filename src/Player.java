public class Player {
    private final String name;
    private int score;
    private final int[] rolls;

    public Player(String name, int numberOfRounds) {
        this.name = name;
        this.score = 0;
        this.rolls = new int[numberOfRounds];
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public int[] getRolls() {
        return rolls;
    }

    public void addScore(int points) {
       this.score +=points;
    }


    // Stores the dice roll value for the given round if the round number is valid.
    public void recordRoll(int round, int rollValue) {
        if (round >= 0 & round < rolls.length) {
            rolls [round] = rollValue;
        } else {
            System.out.println("Invalid round number!");
        }
    }
}