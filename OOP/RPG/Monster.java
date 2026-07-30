package OOP.RPG;

public abstract class Monster {
    private String name;
    private int health;

    Monster(String name, int health){
        this.name = name;
        this.health = health;
    }

    public String getName(){
        return name;
    }

    public int getHealth(){
        return health;
    }

    public void takeDamage(int amount){
        health -= amount;
        System.out.println(name + " took " + amount + " damage! Reamaining HP: " + health);
    }

    public abstract void attack();
}
