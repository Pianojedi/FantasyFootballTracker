/**
 * Represents a quarterback player in fantasy football.
 * Extends FootballPlayer and includes quarterback-specific statistics and calculations.
 *
 * author Jack Donahoe
 * version 1.0
 */
public class QuarterBack extends FootballPlayer {

    private int passAttempts;
    private int passCompleted;
    private int touchdownsPassing;
    private int totalYardsPassing;

    /**
     * Default constructor initializing all values to zero or empty strings.
     */
    public QuarterBack() {
        super("", "Quarter Back", "", 0);
        this.passAttempts = 0;
        this.passCompleted = 0;
        this.touchdownsPassing = 0;
        this.totalYardsPassing = 0;
    }

    /**
     * Parameterized constructor to initialize all quarterback stats.
     * @param name Player name
     * @param nflTeam NFL team name
     * @param gamesPlayed Number of games played
     * @param passAttempts Number of pass attempts
     * @param passCompleted Number of completed passes
     * @param touchdownsPassing Number of passing touchdowns
     * @param totalYardsPassing Total passing yards
     */
    public QuarterBack(String name, String nflTeam, int gamesPlayed,
                       int passAttempts, int passCompleted, int touchdownsPassing, int totalYardsPassing) {
        super(name, "Quarter Back", nflTeam, gamesPlayed);
        setPassAttempts(passAttempts);
        setPassCompleted(passCompleted);
        setTouchdownsPassing(touchdownsPassing);
        setTotalYardsPassing(totalYardsPassing);
    }

    /**
     * Calculates the quarterback's completion percentage.
     * @return Completion percentage as a decimal
     */
    public double completionPercentage() {
        if (passAttempts == 0) {
            return 0.0;
        }
        return (double) passCompleted / passAttempts;
    }

    /**
     * Calculates the average passing yards per game.
     * @return Average passing yards per game
     */
    public double averagePassingYardsPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) totalYardsPassing / gp;
    }

    /**
     * Calculates the average passing touchdowns per game.
     * @return Average touchdowns per game
     */
    public double averageTouchDownsPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) touchdownsPassing / gp;
    }

    /**
     * Calculates and returns the quarterback's player rating.
     * @return Player rating as an integer
     */
    @Override
    public int playerRating() {
        double rating = averageTouchDownsPerGame()
                + (completionPercentage() * 100.0)
                + (averagePassingYardsPerGame() / 5.0);
        return (int) Math.round(rating);
    }

    public int getPassAttempts() {
        return passAttempts;
    }

    public void setPassAttempts(int passAttempts) {
        this.passAttempts = passAttempts;
    }

    public int getPassCompleted() {
        return passCompleted;
    }

    public void setPassCompleted(int passCompleted) {
        this.passCompleted = passCompleted;
    }

    public int getTouchdownsPassing() {
        return touchdownsPassing;
    }

    public void setTouchdownsPassing(int touchdownsPassing) {
        this.touchdownsPassing = touchdownsPassing;
    }

    public int getTotalYardsPassing() {
        return totalYardsPassing;
    }

    public void setTotalYardsPassing(int totalYardsPassing) {
        this.totalYardsPassing = totalYardsPassing;
    }

    /**
     * Returns a string representation of the quarterback with stats and rating.
     * @return String containing quarterback info
     */
    @Override
    public String toString() {
        return String.format(
                "%s%nCompletion Percentage: %.2f, Average Passing Yards Per Game: %.2f%n" +
                        "Average Touch Downs Per Game: %.2f, Player's Rating: %d",
                super.toString(),
                completionPercentage(),
                averagePassingYardsPerGame(),
                averageTouchDownsPerGame(),
                playerRating()
        );
    }
}
