public class DiceGame {
    private final Player player1;
    private final Player player2;
    private final Dice dice;
    private final String[] roundResults;  // Store round results as strings

    public DiceGame(Player player1, Player player2, Dice dice, int rounds) {
        this.player1 = player1;
        this.player2 = player2;
        this.dice = dice;
        this.roundResults = new String[rounds];
    }

    // Play a single round
    public void playRound(int roundIndex) {
        int roll1 = dice.roll();
        int roll2 = dice.roll();

        player1.recordRoll(roundIndex, roll1);
        player2.recordRoll(roundIndex, roll2);

        String result;
        if (roll1 > roll2) {
            player1.addScore(1);
            result = player1.getName() + " wins the round.";
        } else if (roll2 > roll1) {
            player2.addScore(1);
            result = player2.getName() + " wins the round.";
        } else {
            result = "It's a tie.";
        }


        // Stores a formatted string describing the outcome of the current round in the roundResults array
        roundResults[roundIndex] = String.format(
                "Round %d %s rolled %d | %s rolled %d - %s",
                roundIndex + 1,
                player1.getName(), roll1,
                player2.getName(), roll2,
                result
        );
    }

    // Print the result for a specific round
    public void printRoundResult(int roundIndex) {
        System.out.println(roundResults[roundIndex]);
    }

    // Print final report
    public void printFinalReport() {
        System.out.println("\n===== FINAL REPORT =====");
        printPlayerReport(player1);
        printPlayerReport(player2);

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Winner: " + player1.getName());
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Winner: " + player2.getName());
        } else {
            System.out.println("The game is a draw.");
        }
    }

    private void printPlayerReport(Player player) {
        System.out.print(player.getName() + " Rolls: ");
        int[] rolls = player.getRolls();
        for (int roll : rolls) {
            System.out.print(roll + " ");
        }
        System.out.println("| Score: " + player.getScore());
    }
}