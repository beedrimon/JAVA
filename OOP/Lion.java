package OOP;

public class Lion extends Animal {
    
    Lion(String name){
        super(name);
    }


    @Override
    void makeSound() {
        System.out.println(getName() + " lets out a terifying roar!");
    }
}
