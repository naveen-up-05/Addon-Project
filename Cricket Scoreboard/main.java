package Cricket;

import java.util.Scanner;

public class  main2 {

    public static void main(String[] args) {

        CricketScoreboard scoreboard = new CricketScoreboard();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Cricket Scoreboard Menu ---");
            System.out.println("1. Add Runs");
            System.out.println("2. Add Wicket");
            System.out.println("3. Show Score");
            System.out.println("4. Add Player");
            System.out.println("5. Show Players");
            System.out.println("6. Reset Score");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter runs scored: ");
                    int run = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    scoreboard.addRuns(run);
                    break;

                case 2:
                    scoreboard.addWicket();
                    break;

                case 3:
                    scoreboard.showScore();
                    break;

                case 4:
                    System.out.print("Enter player name: ");
                    String name = sc.nextLine();
                    scoreboard.addPlayer(name);
                    break;

                case 5:
                    scoreboard.showPlayers();
                    break;

                case 6:
                    scoreboard.resetScore();
                    break;

                case 7:
                    System.out.println("Exiting Cricket Scoreboard...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
