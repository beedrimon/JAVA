package OOP.RPG;

public class Goblin extends Monster {
    
    Goblin(String name){
        super(name, 50);
    }

    @Override
    public void attack(){
        System.out.println(getName() + " frantically stabs with a rusty dagger!");
    }
}
