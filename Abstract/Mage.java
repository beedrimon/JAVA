package Abstract;

public class Mage extends Player {
    
    Mage(String name){
        super(name);
    }

    public void attack(){
        System.out.println(name + " casts a blazing fireball!");
    }
}
