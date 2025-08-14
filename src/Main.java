import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int rounds = 5;
        String playerName;


        System.out.println("Welcome to the Dice Roller Game!");
        System.out.print("Enter your name: ");
        playerName = scanner.nextLine();


        // Creates the players
        Player player1 = new HumanPlayer(playerName);
        Player player2 = new AIPlayer("Computer", rounds);

        // Creates the dice with (6 sides)
        Dice dice = new Dice(6);

        // Creates the game
        DiceGame game = new DiceGame(player1, player2, dice, rounds);

        // Play game
        for (int round = 0; round < rounds; round++) {
            System.out.println("\nPress Enter to roll dice for round " + (round + 1));
            scanner.nextLine();

            game.playRound(round);

            // Print results for that round
            game.printRoundResult(round);
        }

        // Prints out final report
        game.printFinalReport();

        scanner.close();
    }
}