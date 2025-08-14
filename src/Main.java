import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Series series = new Series();
        int option;

        System.out.println("LATEST SERIES - 2025");
        System.out.println("*****************************************");
        System.out.println("Enter 1 to launch menu or any other key to exit.");

        while (true) {
            System.out.println();
            System.out.print("""
                    (1) Capture a new series
                    (2) Search for the series
                    (3) Update series age restriction
                    (4) Delete a series
                    (5) Print series report - 2025
                    (6) Exit Application
                    """);
            System.out.print("Please select one of the following menu items: ");

            option = scanner.nextInt();

            if (option == 1) {
                series.captureANewSeries();
            } else if (option == 2) {
                series.searchSeries();
            } else if (option == 3) {
                series.updateSeries();
            } else if (option == 4) {
                series.deleteSeries();
            } else if (option == 5) {
                series.seriesReport();
            } else if (option == 6) {
                series.exitApp();
                break; // exit loop
            } else {
                System.out.println("Invalid option. Please try again.");
            }

        }


        scanner.close();
    }
}