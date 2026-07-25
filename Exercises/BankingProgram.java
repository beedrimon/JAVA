import java.util.Scanner;

public class BankingProgram {
    
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        double balance = 0 ;
        int choice; 
        boolean isRunning = true;

        while(isRunning){
            System.out.println("***********************************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***********************************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. EXIT");
            System.out.println("***********************************");
            System.out.print("Enter an option: ");
            choice = scanner.nextInt();

            switch(choice){
                case 1:
                    showDeposit(balance);
                    break;
                case 2:
                    System.out.println("Your new Balance: " + (balance +=deposit()));
                    break;
                case 3:
                    System.out.println("You new Balance: " + (balance -= withdraw(balance)));
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("INVALID OPTION! Try Again.");
            }


        }
        System.out.println("***********************************");
        System.out.println("Thank you for using Banking Program");
        System.out.println("***********************************");
        scanner.close();
    }

    static void showDeposit(double balance){
        System.out.println("***********************************");
        System.out.printf("Your Balance: %.2f\n", balance);
    }
    static double deposit(){
        double amount;

        System.out.print("Enter an amount: ");
        amount = scanner.nextDouble();

        if(amount <= 0){
            System.out.println("Amount can't be negative/zero");
            return 0;
        }
        else if(amount <= 100){
            System.out.println("You cannot deposit amount worth 100 and less than");
            return 0;
        }
        else{
            return amount;
        }
    }

    static double withdraw(double balance){
        double amount;

        System.out.print("Enter the amount you want to withdrawn: ");
        amount = scanner.nextDouble();

        if(amount <= 0){
            System.out.println("Amount can't be less than or equal to zero");
            return 0;
        }
        else if(amount > balance){
            System.out.println("Amount can't exceeds the balance");
            return 0;
        }
        else{
            System.out.printf("You withdrawn: %.2f\n", amount);
            return amount;
        }
    }

}
