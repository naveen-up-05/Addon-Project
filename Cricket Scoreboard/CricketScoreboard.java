package Cricket;

import java.util.ArrayList;

public class CricketScoreboard {

    private int runs = 0;
    private int wickets = 0;
    private int balls = 0;
    private final int MAX_WICKETS = 10;

    private ArrayList<String> players = new ArrayList<>();

    // Add runs
    public void addRuns(int run) {
        runs += run;
        balls++;
        System.out.println(run + " runs added.");
    }

    // Add wicket
    public void addWicket() {
        if (wickets < MAX_WICKETS) {
            wickets++;
            balls++;
            System.out.println("Wicket fallen!");
        } else {
            System.out.println("All wickets are down!");
        }
    }

    // Count overs
    public String countOvers() {
        int overs = balls / 6;
        int remainingBalls = balls % 6;
        return overs + "." + remainingBalls;
    }

    // Calculate run rate
    public double calculateRunRate() {
        double overs = balls / 6.0;
        if (overs == 0) {
            return 0.0;
        }
        return runs / overs;
    }

    // Show score
    public void showScore() {
        System.out.println("\n--- Scoreboard ---");
        System.out.println("Runs    : " + runs);
        System.out.println("Wickets : " + wickets);
        System.out.println("Overs   : " + countOvers());
        System.out.printf("Run Rate: %.2f\n", calculateRunRate());
    }

    // Reset score
    public void resetScore() {
        runs = 0;
        wickets = 0;
        balls = 0;
        players.clear();
        System.out.println("Scoreboard reset successfully!");
    }

    // Add player
    public void addPlayer(String name) {
        players.add(name);
        System.out.println("Player added: " + name);
    }

    // Show players
    public void showPlayers() {
        System.out.println("\n--- Player List ---");
        if (players.isEmpty()) {
            System.out.println("No players added yet.");
        } else {
            for (String player : players) {
                System.out.println(player);
            }
        }
    }
}
