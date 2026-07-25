package Encapsulation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int option;
        double amount;
        boolean isRunning = true;

        Scanner scanner = new Scanner(System.in);
        System.out.println("************************");
        System.out.println("Welcome to Secure Bank!");
        System.out.println("************************");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        BankAccount bankAccount = new BankAccount(name,0);

        do{
            System.out.println("********Menu********");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your option: ");
            option = scanner.nextInt();

            switch(option){
                case 1:
                    System.out.println("Your balance is: " + bankAccount.getBalance());
                    break;
                case 2:
                    System.out.print("Enter the amount you want to deposit: ");
                    amount = scanner.nextDouble();
                    bankAccount.deposit(amount);
                    break;
                case 3:
                    System.out.print("Enter the amount you want to withdraw: ");
                    amount = scanner.nextDouble();
                    bankAccount.withdraw(amount);
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Try again");
                    
            }
        }while(isRunning);
        
        System.out.println("Thank you! Come Again.");

        scanner.close();
    }
}
