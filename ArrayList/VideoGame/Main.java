package ArrayList.VideoGame;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> inventory = new ArrayList<String>();
        String item;
        boolean isRunning = true;
        System.out.println("Welcome to the Game!");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        do{
            System.out.println("----- Main Menu ----- ");
            System.out.println("1. Add an Item");
            System.out.println("2. Delete an Item");
            System.out.println("3. Show Inventory");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();

            scanner.nextLine();

            switch(option){
                case 1: 
                    System.out.print("Enter the item that would you like to add: ");
                    item = scanner.nextLine();
                    System.out.println(item + " has been add to the inventory!");
                    inventory.add(item);
                    System.out.println("Your inventory size has been up to " + inventory.size());
                    break;
                case 2:
                    System.out.print("Enter the item that would you like to discard: ");
                    item = scanner.nextLine();
                    System.out.println(item + " has been removed to your inventory.");
                    inventory.remove(item);
                    System.out.println("Your inventory size decreased to" + inventory.size());
                    break;
                case 3:
                    System.out.println("------"+ name + "'s Current Inventory------");
                    for(int i = 0 ; i < inventory.size() ; i++){
                        System.out.println((i + 1) + ". " + inventory.get(i));
                    }
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    continue;
            }

        }while(isRunning);

        scanner.close();

    }
}
