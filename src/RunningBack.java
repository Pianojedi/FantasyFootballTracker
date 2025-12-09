/**
 * Represents a running back player in fantasy football.
 * Extends FootballPlayer and includes rushing statistics and calculations.
 *
 * @author Jack Donahoe
 * @version 1.0
 */
public class RunningBack extends FootballPlayer {

    private int runningAttempts;
    private int totalRunningYards;
    private int touchdowns;

    /**
     * Default constructor initializing all fields to zero or empty values.
     */
    public RunningBack() {
        super("", "Running Back", "", 0);
        this.runningAttempts = 0;
        this.totalRunningYards = 0;
        this.touchdowns = 0;
    }

    /**
     * Parameterized constructor initializing all running back stats.
     * @param name Player name
     * @param nflTeam NFL team name
     * @param gamesPlayed Number of games played
     * @param runningAttempts Number of rushing attempts
     * @param totalRunningYards Total rushing yards
     * @param touchdowns Number of rushing touchdowns
     */
    public RunningBack(String name, String nflTeam, int gamesPlayed,
                       int runningAttempts, int totalRunningYards, int touchdowns) {
        super(name, "Running Back", nflTeam, gamesPlayed);
        setRunningAttempts(runningAttempts);
        setTotalRunningYards(totalRunningYards);
        setTouchdowns(touchdowns);
    }

    /**
     * Calculates average rushing yards per game.
     * @return Average yards per game
     */
    public double averageYardsPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) totalRunningYards / gp;
    }

    /**
     * Calculates average rushing yards per attempt.
     * @return Average yards per attempt
     */
    public double averageYardsPerAttempt() {
        if (runningAttempts == 0) {
            return 0.0;
        }
        return (double) totalRunningYards / runningAttempts;
    }

    /**
     * Calculates average touchdowns per game.
     * @return Average touchdowns per game
     */
    public double averageTouchDownsPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) touchdowns / gp;
    }

    /**
     * Calculates and returns the running back's player rating.
     * @return Player rating as an integer
     */
    @Override
    public int playerRating() {
        double rating = averageTouchDownsPerGame()
                + averageYardsPerAttempt()
                + (averageYardsPerGame() / 5.0);
        return (int) Math.round(rating);
    }

    public int getRunningAttempts() {
        return runningAttempts;
    }

    public void setRunningAttempts(int runningAttempts) {
        this.runningAttempts = runningAttempts;
    }

    public int getTotalRunningYards() {
        return totalRunningYards;
    }

    public void setTotalRunningYards(int totalRunningYards) {
        this.totalRunningYards = totalRunningYards;
    }

    public int getTouchdowns() {
        return touchdowns;
    }

    public void setTouchdowns(int touchdowns) {
        this.touchdowns = touchdowns;
    }

    /**
     * Returns a string representation of the running back with stats and rating.
     * @return String containing running back info
     */
    @Override
    public String toString() {
        return String.format(
                "%s%nRunning Yards Per Game: %.2f, Running Yards Per Attempt: %.2f%n" +
                        "Average Touch Downs Per Game: %.2f, Player's Rating: %d",
                super.toString(),
                averageYardsPerGame(),
                averageYardsPerAttempt(),
                averageTouchDownsPerGame(),
                playerRating()
        );
    }
}
