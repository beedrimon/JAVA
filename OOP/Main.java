package OOP;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Animal[] animal = new Animal[2];

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the name for the Lion: ");
        String lionName = scanner.nextLine();

        System.out.print("Enter the name for the Dolphin: ");
        String dolphinName = scanner.nextLine();

        animal[0] = new Lion(lionName);
        animal[1] = new Dolphin(dolphinName);

        for(Animal pet : animal){
            pet.makeSound();
            pet.eat();
        }
        
        Dolphin dolphin = new Dolphin(dolphinName);

        dolphin.performTrick();

        scanner.close();
        }
}
