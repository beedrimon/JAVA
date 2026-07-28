package Aggregation;

public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Randy", "Sniper");
        Player player2 = new Player("Orton", "Fighter");
        Player player3 = new Player("Keith", "Tank");
        Player player4 = new Player("Kengks", "Marksman");

        Team team1 = new Team("Kiki");
        Team team2 = new Team("Lili");
        
        team1.addPlayer(player1);
        team1.addPlayer(player2);
        team1.addPlayer(player3);

        team1.showRoster();
        System.out.println();
        team2.addPlayer(player4);
        team2.showRoster();


    }
}
