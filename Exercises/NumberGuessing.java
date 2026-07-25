import java.util.Random;
import java.util.Scanner;

public class NumberGuessing{
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int min = 1;
        int max = 100;
        int randomNumber = random.nextInt(min, max + 1);

        System.out.println("--- Welcome to Number Guessing Game ---");
        System.out.printf("Guess a number between %d and %d\n", min, max);

        do {
            while(true){
                System.out.print("Enter a guess number: ");
                if(scanner.hasNextInt()){
                    guess = scanner.nextInt();
                    attempts++;
                    if(guess > randomNumber){
                        System.out.println("TOO HIGH! Try again!");
                    }else if(guess < randomNumber){
                        System.out.println("TOO LOW! Try again!");
                    }else{
                        System.out.printf("You are correct! The random number was %d!\n", randomNumber);
                        System.out.printf("# of attempts: %d\n", attempts);
                    }
                    break;
                }else{
                    System.out.println("Invalid! Enter a valid number");
                    scanner.next();
                }
            }
        } while (guess != randomNumber);

        scanner.nextLine();

        System.out.println("\nThank you for using our game!");

        scanner.close();
        
    }
}