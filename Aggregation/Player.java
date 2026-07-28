package Aggregation;

public class Player {
    private String name;
    private String role;

    Player(String name, String role){
        this.role = role;
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public String getRole(){
        return role;
    }
}
