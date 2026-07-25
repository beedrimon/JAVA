package Abstract;

public class Warrior extends Player {
    
    Warrior(String name){
        super(name);
    }

    public void attack(){
        System.out.println(name + " swings a massive broadsword!");
    }
}
