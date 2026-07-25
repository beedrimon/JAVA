package Interface;

import java.util.Random;

public class Villager implements Interactable {
    int min = 1;
    int max = 4;
    Random random = new Random();

    int randomAction = random.nextInt(min, max);


    @Override
    public void interact(){
        if(randomAction == 1){
            System.out.println("Hello traveler! Beautiful day to save the world, isn't?");
        }
        else if(randomAction == 2){
            System.out.println("Hi! Habibi");
        }
        else if(randomAction== 3){
            System.out.println("Shut up! Madapaka.");
        }
    }
}
