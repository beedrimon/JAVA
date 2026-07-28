package Aggregation;

public class Team{
    private String teamName;
    private Player[] rosters;
    private int playerCount;

    Team(String teamName){
        this.teamName = teamName;
        this.rosters = new Player[3];
        this.playerCount = 0;

    }

    public void addPlayer(Player newPlayer){
        if(playerCount < 3){
            rosters[playerCount] = newPlayer;
            playerCount ++;
        }
        else{
            System.out.println("The team is full!");
        }
    }

    public void showRoster(){
        System.out.println(teamName);
        for(int i = 0 ; i < playerCount ; i++){
            System.out.println(rosters[i].getName() + " - " + rosters[i].getRole());
        }
    }
    
}
