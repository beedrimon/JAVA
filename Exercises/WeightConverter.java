import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weight;
        double newWeight;
        int choice;
        String response;

        do {
            System.out.println("---Weight Conversion Program---");
            System.out.println("1. Convert lbs to kg");
            System.out.println("2. Convert kg to lbs");
            
            // OPTION MENU LOOP
            while (true) {
                System.out.print("Choose an option: ");
                
                // Prevent crash if user types a letter for the menu choice
                if (input.hasNextInt()) {
                    choice = input.nextInt();
                    
                    if (choice == 1 || choice == 2) {
                        if (choice == 1) {
                            while(true) {
                                System.out.print("\nEnter the weight in lbs: ");
                                if(input.hasNextDouble()) {
                                    weight = input.nextDouble();
                                    newWeight = weight / 2.20462;
                                    System.out.printf("New Weight (kg): %.2f", newWeight);
                                    break;
                                } else {
                                    System.out.println("Invalid input! Enter a valid number.");
                                    input.next(); //
                                }
                            }
                        } else if (choice == 2) {
                            while(true) {
                                System.out.print("\nEnter the weight in kg: ");
                                if(input.hasNextDouble()) {
                                    weight = input.nextDouble();
                                    newWeight = weight * 2.20462;
                                    System.out.printf("New Weight (lbs): %.2f", newWeight);
                                    break;
                                } else {
                                    System.out.println("Invalid input! Enter a valid number.");
                                    input.next();
                                }
                            }
                        }
                        
                        break;
                        
                    } else {
                        System.out.println("Invalid option! (1 or 2)");
                    }
                } else {
                    System.out.println("Invalid input! Please enter 1 or 2.");
                    input.next();
                }
            }

            // Clear scanner buffer before reading the Y/N string
            input.nextLine(); 
            System.out.print("\n\nDo you want to try again?(Y/N): ");
            response = input.nextLine().toUpperCase();
            System.out.println("");
            
        } while (response.equals("Y"));

        System.out.println("Thank you for using our program!");
        input.close();
    }
}