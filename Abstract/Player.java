package Abstract;

public abstract class Player {
    String name;
    int health = 100;

    Player(String name){
        this.name = name;
    }

    public void takeDamage(int amount){
        health -= amount;
        System.out.println(name + " took " + amount + " damage! Health is now " + health);
    }

    public abstract void attack();
}
