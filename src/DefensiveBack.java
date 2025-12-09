/**
 * Represents a defensive back player in fantasy football.
 * Extends FootballPlayer and includes defensive-specific statistics and calculations.
 *
 * @author Jack Donahoe
 * @version 1.0
 */
public class DefensiveBack extends FootballPlayer {

    private int tackles;
    private int interceptions;
    private int forcedFumbles;

    /**
     * Default constructor initializing all values to zero or empty strings.
     */
    public DefensiveBack() {
        super("", "Defensive Back", "", 0);
        this.tackles = 0;
        this.interceptions = 0;
        this.forcedFumbles = 0;
    }

    /**
     * Parameterized constructor initializing all defensive stats.
     * @param name Player name
     * @param nflTeam NFL team name
     * @param gamesPlayed Number of games played
     * @param tackles Number of tackles
     * @param interceptions Number of interceptions
     * @param forcedFumbles Number of forced fumbles
     */
    public DefensiveBack(String name, String nflTeam, int gamesPlayed,
                         int tackles, int interceptions, int forcedFumbles) {
        super(name, "Defensive Back", nflTeam, gamesPlayed);
        setTackles(tackles);
        setInterceptions(interceptions);
        setForcedFumbles(forcedFumbles);
    }

    /**
     * Calculates average tackles per game.
     * @return Average tackles per game
     */
    public double averageTacklesPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) tackles / gp;
    }

    /**
     * Calculates average interceptions per game.
     * @return Average interceptions per game
     */
    public double averageInterceptionsPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) interceptions / gp;
    }

    /**
     * Calculates average forced fumbles per game.
     * @return Average forced fumbles per game
     */
    public double averageForcedFumblesPerGame() {
        int gp = getGamesPlayed();
        if (gp == 0) {
            return 0.0;
        }
        return (double) forcedFumbles / gp;
    }

    /**
     * Calculates and returns the defensive player's rating.
     * @return Player rating as an integer
     */
    @Override
    public int playerRating() {
        double rating = (averageTacklesPerGame()
                + averageInterceptionsPerGame()
                + (averageForcedFumblesPerGame() / 5.0)) * 10.0;
        return (int) Math.round(rating);
    }

    public int getTackles() {
        return tackles;
    }

    public void setTackles(int tackles) {
        this.tackles = tackles;
    }

    public int getInterceptions() {
        return interceptions;
    }

    public void setInterceptions(int interceptions) {
        this.interceptions = interceptions;
    }

    public int getForcedFumbles() {
        return forcedFumbles;
    }

    public void setForcedFumbles(int forcedFumbles) {
        this.forcedFumbles = forcedFumbles;
    }

    /**
     * Returns a string representation of the defensive back with stats and rating.
     * @return String containing defensive back info
     */
    @Override
    public String toString() {
        return String.format(
                "%s%nTackles Per Game: %.2f, Interceptions Per per Game: %.2f%n" +
                        "Forced Fumbles Per Game: %.2f, Player's Rating %d",
                super.toString(),
                averageTacklesPerGame(),
                averageInterceptionsPerGame(),
                averageForcedFumblesPerGame(),
                playerRating()
        );
    }
}
