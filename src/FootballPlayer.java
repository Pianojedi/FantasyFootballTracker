/**
 * Abstract class representing a generic football player.
 * Holds basic information common to all player types and defines an abstract rating method.
 *
 * @author Jack Donahoe
 * @version 1.0
 */
public abstract class FootballPlayer {

    private String name;
    private String position;
    private String nflTeam;
    private int gamesPlayed;

    /**
     * Default constructor initializing all fields to default values.
     */
    public FootballPlayer() {
        this.name = "";
        this.position = "";
        this.nflTeam = "";
        this.gamesPlayed = 0;
    }

    /**
     * Parameterized constructor initializing all instance variables.
     * @param name Player's name
     * @param position Player's position
     * @param nflTeam Player's NFL team
     * @param gamesPlayed Number of games played
     */
    public FootballPlayer(String name, String position, String nflTeam, int gamesPlayed) {
        setName(name);
        setPosition(position);
        setNflTeam(nflTeam);
        setGamesPlayed(gamesPlayed);
    }

    /**
     * Abstract method to calculate a player's rating.
     * @return Player's rating as an integer
     */
    public abstract int playerRating();

    /**
     * Compares this player's rating to another player's rating.
     * @param other The other FootballPlayer to compare with
     * @return Positive if this player has a higher rating, negative if lower, zero if equal
     */
    public int compareTo(FootballPlayer other) {
        return Integer.compare(this.playerRating(), other.playerRating());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getNflTeam() {
        return nflTeam;
    }

    public void setNflTeam(String nflTeam) {
        this.nflTeam = nflTeam;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public void setGamesPlayed(int gamesPlayed) {
        this.gamesPlayed = gamesPlayed;
    }

    /**
     * Returns a formatted string with the player's name, position, and team.
     * @return String representation of the player
     */
    @Override
    public String toString() {
        return String.format("Name: %s, Position: %s, NFL Team: %s", name, position, nflTeam);
    }
}
