import java.util.Scanner;

public class Array{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] fruits = {"apple", "banana", "orange", "pineapple"};
        String target;
        boolean isRunning = true;
        String response;
        // for(int i = 0; i < fruits.length ; i++){
        //     System.err.println(fruits[i]);
        // }

        while(isRunning){
            boolean isFound = false;
            System.out.print("Enter the fruit you want to search: ");
            target = scanner.next().toLowerCase();

            for(int i = 0 ; i < fruits.length ; i++){
                if(target.equals(fruits[i])){
                    System.out.println("Elements found at index: " + i);
                    isFound = true;
                    break;
                }
            }

            if(!isFound){
                System.out.println("Element not found in the array! Try again!\n");
            }

            do{
            System.out.print("Do you want to try again?(y/n): ");
            response = scanner.next().toLowerCase();
            switch (response) {
                case "y":
                    break;
                case "n":
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid input! Try again!");
                    break;
            }
            }while(!response.equals("y") && !response.equals("n"));
            
            
        }

        
        scanner.close();
    }
}