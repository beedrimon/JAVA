package Composition.GamingLaptop;

public class Battery {
    private int capacity;
    private int currentCharge;
    
    Battery(int capacity){
        this.capacity = capacity;
        this.currentCharge = capacity;
    }

    public void drain(int amount){
        if(currentCharge <= 0){
            System.out.println("The current charge is equal to zero. Charge your laptop");
        }
        else if(amount < 0){
            System.out.println("The app must have a drain capability of greater than 0");
        }
        else if(currentCharge < amount){
            System.out.println("The app's battery draining is not compatible with your laptop");
        }else{
            currentCharge -= amount;
            System.out.println("Battery drained by " + amount + ". Current charge " + currentCharge + "/" + capacity);
        }
    }
}
