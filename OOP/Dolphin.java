package OOP;

public class Dolphin extends Animal implements Performable{
    
    Dolphin(String name){
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println(getName() + " clicks and squeaks happily!");
    }

    @Override
    public void performTrick() {
        System.out.println(getName() + " does a massive backflip out of the water!");
    }
}