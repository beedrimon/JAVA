package OOP.RPG;

import java.util.ArrayList;

public class Main{
    public static void main(String[] args) {

        ArrayList<Monster> monsters = new ArrayList();

        Dragon dragon = new Dragon("Karag");
        Goblin goblin = new Goblin("Gobta");

        monsters.add(dragon);
        monsters.add(goblin);


        for(int i = 0 ; i < monsters.size() ; i++){
           // Grab the current monster
            Monster currentMonster = monsters.get(i); 
            
            // POLYMORPHISM IN ACTION: 
            // Java automatically knows to use the Dragon print statement for Karag 
            // and the Goblin print statement for Gobta.
            currentMonster.attack();
            
            // They both share the exact same damage logic from the parent class
            currentMonster.takeDamage(20);
            
            System.out.println("----------------------------");
        }
    }
}