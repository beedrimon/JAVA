package Composition;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the model of the car: ");
        String model = scanner.nextLine();

        System.out.print("Enter the engine type of the car: ");
        String engineType = scanner.nextLine();

        System.out.print("Enter the engine horsepower of the car: ");
        int horsepower = scanner.nextInt();

        Car car = new Car(model, engineType, horsepower);
        
        car.startCar();

        scanner.close();
    }
}
