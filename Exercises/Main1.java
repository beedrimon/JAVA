import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        boolean isRunning = true;
        int option;
        

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Virtual Pet Simulator!");
        System.out.println("**********************************");
        System.out.print("What do you want to name your pet? ");
        String petName = scanner.nextLine();
        //VirtualPet myPet = new VirtualPet(petName);
        Dog dog = new Dog(petName);
        
        // This is how you create a new Object from your blueprint!
        
        // Create your do-while loop and switch statement here!
        // Create a while loop with a menu (just like your Banking Program!) with these options:

        // 1. Feed Pet
        // 2. Play with Pet
        // 3. Check Status
        // 4. Quit

        do{
            System.out.println("\n1. Feed Pet");
            System.out.println("2. Play with pet");
            System.out.println("3. Check Status");
            System.out.println("4. Quit");
            System.out.print("Choose an option: ");
            option = scanner.nextInt();

            switch(option){
                case 1:
                    dog.feed();
                    break;
                case 2:
                    dog.play();
                    break;
                case 3:
                    dog.checkstatus();
                    dog.bark();
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option! Try again!");
                    continue;
            }
        }while(isRunning);

        System.out.println("Thank you for playing!");
        // When the user chooses option 1, you will call: myPet.feed();
        
        scanner.close();
    }
}