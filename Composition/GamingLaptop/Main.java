package Composition.GamingLaptop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String brand;
        int batteryCapacity = 100;
        int amount;

        System.out.print("Enter your laptop brand: ");
        brand = scanner.nextLine();

        System.out.print("Enter your the app battery usage amount: ");
        amount = scanner.nextInt();
        Laptop laptop = new Laptop(brand, batteryCapacity);

        laptop.playGame(amount);
        

        scanner.close();
    }


}
