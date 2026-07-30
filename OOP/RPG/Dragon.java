package OOP.RPG;

public class Dragon extends Monster {
    
    Dragon(String name){
        super(name, 500);
    }

    @Override
    public void attack(){
        getName();
        System.out.println(getName() + " breathes a massive cone of fire!");
    }
}
