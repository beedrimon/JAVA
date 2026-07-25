import java.util.Scanner;

public class shopping {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        /*String food;
        double price;
        int quantity;
        double totalPrice;

        System.out.print("Enter the food item: ");
        food = scanner.nextLine();
        System.out.print("Enter the price: ");
        price = scanner.nextDouble();
        System.out.print("Enter the quantity: ");
        quantity = scanner.nextInt();
        totalPrice = quantity * price;
       System.out.println();
        System.out.println("You have bought " + quantity + " " + food);
        System.out.println("You have a total of P" + totalPrice); */

        int age;

        System.out.print("Enter your age(years): ");
        age = scanner.nextInt();

        if(age <= 1){
            System.out.println("You are an infant");            
        }
        else if(age >= 2 && age <=12){
            System.out.println("You are a kid");
        }
        else if(age >= 13 && age <=18){
            System.out.println("You are a teenager");
        }
        else if(age >= 19 && age <= 20){
            System.out.println("You are a young adult");
        }else if(age >= 21 && age <=59){
            System.out.println("You are an adult");
        }else{
            System.out.println("You are a senior");
        }

        scanner.close();
    }
}