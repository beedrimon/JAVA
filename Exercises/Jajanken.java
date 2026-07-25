import java.util.Random;
import java.util.Scanner;

public class Jajanken {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String response;

        do{

            while(true){
                System.out.print("Enter your move: ");
                playerChoice = scanner.next().toLowerCase();

                if(playerChoice.equals("rock") || playerChoice.equals("paper") || playerChoice.equals("scissors")){
                    break;
                }
                else{
                    System.out.println("Invalid choice! Try again!");
                }
            }

            computerChoice = choices[random.nextInt(choices.length)];
            System.out.println("Computer Choice: " + computerChoice);

            if(playerChoice.equals(computerChoice)){
                System.out.println("It's a tie!");
            }
            else if((playerChoice.equals("rock") && computerChoice.equals("scissors")) || 
            (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
            (playerChoice.equals("scissors") && computerChoice.equals("paper"))){
                System.out.println("You win!");
            }
            else{
                System.out.println("You lose!");
            }

            while(true){
            System.out.print("Do you want to play again? (yes/no): ");
            response = scanner.next().toLowerCase();
            if(response.equals("yes") || response.equals("no")){
                break;
            }
            else{
                System.out.println("Invalid response! Try again!");
            }
            }
            System.out.println("***************************************");
        }while(response.equals("yes"));

        System.out.println("Thank you for playing our game!");

        scanner.close();
    }
}
