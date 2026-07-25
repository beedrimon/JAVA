import java.util.Scanner;
import java.util.Random;

public class SlotMachine {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        
        double balance = 150;
        double bet;
        double payout; 
        String[] row;
        String response;
        boolean isRunning = true;


        do{
            System.out.println("Welcome to Java Slot Machine Game!");
            System.out.println("Symbols: 1 | 2 | 3 | 4 | 5");
            
            if(balance > 0){
                while(balance > 0){
                System.out.println("Current balance: P" + balance);
                System.out.print("Enter the amount of your bet: P");
                bet = scanner.nextDouble();


                if(balance <= 0){
                    System.out.println("You have insufficient funds!");
                    break;
                }
                else if(bet > balance){
                    System.out.println("Bet can't exceed the balance!");
                    continue;
                }
                else{
                    balance -= bet;
                }

                System.out.println("Spinning...");
                row = spinRow();
                payout = getPayout(row, bet);

                if(payout > 0){
                    System.out.println("You have won P" + payout);
                    balance += payout;
                }else{
                    System.out.println("Sorry you lost this round!");
                }
            }
            }
            else{
                System.out.println("************************");
                System.out.println("You have zero balance!");
                System.out.print("Do you want to make a deposit?(y/n) ");
                response = scanner.next().toLowerCase();
                if(response.equals("y")){
                    balance +=deposit();
                    System.out.printf("Your new balance is: %.2f \n" ,balance);
                }
                else{
                    break;
                }
            }
            

            System.out.print("Do you want to play again? (y/n) ");
                response = scanner.next().toLowerCase();
                if(response.equals("y")){
                    continue;
                }
                else{
                    isRunning = false;
                }
        }while(isRunning); 
        

        System.out.println("Thank you for playing Java Slot Machine Game!");
        
        
        scanner.close();
    }

    static double deposit(){
        double amount;

        System.out.print("Enter an amount: ");
        amount = scanner.nextDouble();

        if(amount <= 0){
            System.out.println("Amount can't be negative/zero");
            return 0;
        }
        else if(amount < 100){
            System.out.println("You cannot deposit amount worth less than 100");
            return 0;
        }
        else{
            return amount;
        }
    }

    static String[] spinRow(){
        Random random = new Random();
        String[] symbols = {"1","2","3","4","5"};
        String[] rows = new String[3];

        for(int i = 0 ; i < 3 ; i++){
            rows[i] = symbols[random.nextInt(symbols.length)];
        }

        // The previous print statement had invalid syntax.
        // This is one way to print the results with separators.
        System.out.println("**************");
        System.out.println(rows[0] + " | " + rows[1] + " | " + rows[2]);
        System.out.println("**************");

        return rows;
    }

static double getPayout(String[] row, double bet){
    
    if(row[0].equals(row[1]) && row[1].equals(row[2])){
        switch (row[0]){
            case "1":
                return bet * 3;
            case "2": 
                return bet * 4;
            case "3":
                return bet * 5;
            case "4":
                return bet * 10;
            case "5":
                return bet * 20;
            default:
                return 0;
        }
    }
    else if((row[0].equals(row[1]) || row[0].equals(row[2]))){
        switch (row[0]) {
            case "1":
                return  bet * 2;
            case "2":
                return  bet * 3;
            case "3":
                return bet * 4;
            case "4":
                return bet * 5;
            case "5":
                return bet * 10;
            default:
                return 0;
        }
    }
    else if(row[1].equals(row[2])){
            switch (row[1]) {
            case "1":
                return bet * 2;
            case "2":
                return bet * 3;
            case "3":
                return bet * 4;
            case "4":
                return bet * 5;
            case "5":
                return bet * 10;
            default:
                return 0;
        }
    }

    return 0;
}
}
