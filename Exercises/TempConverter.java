import java.util.Scanner;

public class TempConverter{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double temp;
        double newTemp;
        String unit;
        String response;

        do{
            System.out.println("---Temperature  Converter Program---");
            while (true) {
                System.out.print("Enter the temperature: ");
                if (input.hasNextDouble()) {
                    temp = input.nextDouble();
                    input.nextLine(); // Consume the newline character after the number
                    break; // Exit loop if input is valid
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    input.nextLine(); // Consume the invalid line of input to prevent an infinite loop
                }
            }

            while (true) {
                System.out.print("Convert to Celsius or Fahrenheit (C or F): ");
                unit = input.nextLine().toUpperCase();
                if (unit.equals("C") || unit.equals("F")) {
                    break;
                } else {
                    System.out.println("Invalid input. Please enter C or F only.");
                }
            }
            
            newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : ((temp * 9 / 5) + 32);
            System.out.printf("The temperature is %.1f°%s\n", newTemp, unit);
            
            System.out.print("Do you want to input again?(y/n): ");
            response = input.nextLine().toUpperCase();
            System.out.println("\n");
        }while(response.equals("Y"));

        System.out.println("Thank you for using the program!");
        input.close();
    }
}