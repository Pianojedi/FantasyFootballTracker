public class FantasyFootballTester {
    public static void main(String[] args) {

        QuarterBack qb1 = new QuarterBack(
                "Phil Sims", "Giants", 2,
                20, 5, 3, 1000); // 25% comp, 500 yds/game, 1.5 TD/G -> ~126.5 => 127
        QuarterBack qb2 = new QuarterBack(
                "Steve Young", "49ers", 4,
                40, 10, 6, 1500); // 25% comp, 375 yds/game, 1.5 TD/G -> ~101.5 => 102


        RunningBack rb1 = new RunningBack(
                "Jim Brown", "Browns", 12,
                128, 1250, 8); // ~104.17 yds/G, 9.77 yds/att, 0.67 TD/G -> ~31
        RunningBack rb2 = new RunningBack(
                "Saquon Barkley", "Giants", 10,
                100, 1140, 7); // ~114.0 yds/G, 11.4 yds/att, 0.7 TD/G


        DefensiveBack db1 = new DefensiveBack(
                "Spider Lockart", "Giants", 14,
                20, 5, 3); // ~1.43, 0.36, 0.21 -> rating ~18
        DefensiveBack db2 = new DefensiveBack(
                "Aqib Talib", "Rams", 14,
                30, 7, 6); // ~2.14, 0.50, 0.43 -> rating ~27


        FantasyFootballTeam team1 = new FantasyFootballTeam("UWF Argos", "Mr. Donahoe", 6);
        FantasyFootballTeam team2 = new FantasyFootballTeam("Lexington Lightning Rods", "Mr. Alex", 6);

        team1.addPlayer(qb1);
        team1.addPlayer(rb1);
        team1.addPlayer(db1);

        team2.addPlayer(qb2);
        team2.addPlayer(rb2);
        team2.addPlayer(db2);


        System.out.println(team1);
        System.out.println();
        System.out.println(team2);
        System.out.println();


        System.out.println("Testing Finding player by position");
        System.out.println(team1.findPlayerbyPosition("Quarter Back"));
        System.out.println();


        System.out.println("Testing comparing two players rating");
        System.out.println("Comparing " + qb1.getName() + " with " + qb2.getName());
        int cmp = qb1.compareTo(qb2);
        if (cmp > 0) {
            System.out.println(qb1.getName() + " has a higher rating;");
        } else if (cmp < 0) {
            System.out.println(qb2.getName() + " has a higher rating;");
        } else {
            System.out.println("Both players have equal ratings;");
        }
    }
}
