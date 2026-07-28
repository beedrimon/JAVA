package OOP;

public abstract class Animal {

    private String name;
    private int energy = 100;

    Animal(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public int getEnergy(){
        return energy;
    }

    public void eat(){
        energy += 20;
        System.out.println(name + " eats some food. Energy is now " + energy);
    }

    abstract void makeSound();
    

}
