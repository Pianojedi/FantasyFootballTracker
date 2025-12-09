/**
 * Represents a fantasy football team containing multiple players.
 * Provides methods to add players, search by position, and display team details.
 *
 * @author Jack Donahoe
 * @version 1.0
 */
public class FantasyFootballTeam {

    private String teamName;
    private String teamOwner;
    private FootballPlayer[] roster;
    private int size;

    /**
     * Constructs a FantasyFootballTeam with a given name, owner, and capacity.
     * @param teamName Name of the team
     * @param teamOwner Name of the team owner
     * @param capacity Maximum number of players the team can hold
     */
    public FantasyFootballTeam(String teamName, String teamOwner, int capacity) {
        this.teamName = teamName;
        this.teamOwner = teamOwner;
        this.roster = new FootballPlayer[capacity];
        this.size = 0;
    }

    /**
     * Adds a player to the team's roster if space is available.
     * @param p The FootballPlayer to add
     */
    public void addPlayer(FootballPlayer p) {
        if (p == null) {
            System.out.println("Error: cannot add null player.");
            return;
        }
        if (size >= roster.length) {
            System.out.println("Error: roster is full.");
            return;
        }
        roster[size++] = p;
    }

    /**
     * Finds all players at a specific position on the team.
     * @param position The position to search for
     * @return String of player names or message if none found
     */
    public String findPlayerbyPosition(String position) {
        String result = "";
        for (int i = 0; i < size; i++) {
            if (roster[i].getPosition().equalsIgnoreCase(position)) {
                result += roster[i].getName() + "\n";
            }
        }
        if (result.equals("")) {
            result = "No player at " + position + " found.";
        }
        return result;
    }

    /**
     * Returns a formatted string with team and player details.
     * @return String representation of the fantasy football team
     */
    @Override
    public String toString() {
        String result = "Team Name: " + teamName + " Owner: " + teamOwner + "\n";
        for (int i = 0; i < size; i++) {
            result += roster[i].toString() + "\n";
        }
        return result;
    }
}
