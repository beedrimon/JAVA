package Abstract;

public class Main {

    public static void main(String[] args) {
        Warrior warrior = new Warrior("Kurdapyo");
        Mage mage = new Mage("Dodong");

        warrior.attack();
        mage.attack();

        warrior.takeDamage(20);
        mage.takeDamage(20);

    }

}
