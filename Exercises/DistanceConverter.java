import java.util.Scanner;

public class DistanceConverter{
    
    static double milesToKm(double miles){
        return miles * 1.60934;
    }

    static double kmToMiles(double kilometer){
        return kilometer / 1.60934;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double miles;
        double kilometer;
        String response;

        do{
            System.out.println("--- Distance Converter ---");
            System.out.println("1. Miles to Kilometer");
            System.out.println("2. Kilometer to Miles");
            System.out.print("Choose an option: ");
            int option = input.nextInt();

            if(option == 1){
                System.out.print("Enter the Miles: ");
                miles = input.nextDouble();
                System.out.printf("Converted Kilometers: %.2f", milesToKm(miles));
            }else if(option == 2){
                System.out.print("Enter the Kilometers: ");
                kilometer = input.nextDouble();
                System.out.printf("Converted Miles: %.2f", kmToMiles(kilometer));
            }else{
                System.out.println("Enter a valid input!");
            }

            System.out.print("\nDo you want to do another conversion? (y/n): ");
            response = input.next().toUpperCase();

        }while(response.equals("Y"));

        System.out.println("Thank you for using Distance Converter!");
        
        
        input.close();
    }
}