package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the # of foods that you like: ");
        int numOfFoods = scanner.nextInt();
        scanner.nextLine();

        for(int i = 1 ; i < numOfFoods ; i++){
            System.out.print("Enter a food: ");
            String food = scanner.nextLine();
            foods.add(food);
        }

        System.out.println(foods);
        scanner.close();

    }
}
