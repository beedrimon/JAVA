package Encapsulation;

import java.util.Scanner;

public class BankAccount {
    private String accountHolder;
    private double balance;
    private double amount;

    BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public double getBalance(){
        return balance;
    }

    public double deposit(double amount){
        if(amount < 0){
            System.out.println("Your initial deposit must be greater than zero.");
            return 0;
        }else{
            balance += amount;
            System.out.println("You deposit an amount of: " + amount);
            System.out.println("Your new balance is: " + balance);
            return balance;
        }
    }

    public double withdraw(double amount){
        if(amount > balance){
            System.out.println("The withdrawal amount must not exceed the balance.");
            return 0;
        }
        else if(amount <= 0){
            System.out.println("The withdrawal amount must be greater than zero!");
            return 0;
        }else{
            balance -= amount;
            System.out.println("You have successfully withdraw: " + amount);
            System.out.println("Your new balance is: " + balance);
            return balance;
        }
    }
}
