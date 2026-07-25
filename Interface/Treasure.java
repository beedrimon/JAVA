package Interface;

import java.util.Random;

public class Treasure implements Interactable {
    int min = 1;
    int max = 4;
    Random random = new Random();

    int randomAction = random.nextInt(min, max);

    @Override
    public void interact(){
        if(randomAction == 1){
            System.out.println("You open the dusty chest and find 100 gold coins.");
        }
        else if(randomAction == 2){
            System.out.println("You slowly open the heavy chest... and find a shiny new sword!");
        }
        else if(randomAction== 3){
            System.out.println("You got an empty chest! I'm sorry");
        }
        
    }
}
