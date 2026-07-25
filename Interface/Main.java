package Interface;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Interactable interactable;
        boolean isRunning = true;
        String response;
        Scanner scanner = new Scanner(System.in);

        do{
            while(true){
                System.out.print("What thing do you want to interact? (Treasure/Villager): ");
                String interact = scanner.nextLine().toLowerCase();

                if(interact.equals("treasure")){
                    interactable = new Treasure();
                    interactable.interact();
                    break;
                }else if(interact.equals("villager")){
                    interactable = new Villager();
                    interactable.interact();
                    break;
                }else{
                    System.out.println("Try Again!");
                }
            }

            while(true){
            System.out.print("Do you want to interact again? (y/n): ");
            response = scanner.nextLine().toLowerCase();
            if(response.equals("y")){
                break;
            }else if(response.equals("n")){
                isRunning = false;
                break;
            }else{
                System.out.println("Invalid Input");
            }
            }
            
        }while(isRunning);

        System.out.println("Thank you for playing!");

        
        
        scanner.close();
    }
}
