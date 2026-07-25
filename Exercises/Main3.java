import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;
        int option;
        int option2;
        String response;
        boolean isDriving = true;   

        System.out.println("***************************");
        System.out.println("Welcome to the Race Track!");
        do{
            System.out.println("***************************");
            System.out.print("Enter your brand car: ");
            String brand = scanner.next();
            System.out.println("What car do you want? ");
            System.out.println("1. Super Car");
            System.out.println("2. Regular Car");

            Vehicle vehicle = new Vehicle(brand);
            RaceCar raceCar = new RaceCar(brand);

            System.out.print("Enter your option: ");
            option = scanner.nextInt();

            while(isDriving){
                System.out.println("***************");
                System.out.println("Vehicle Pedals");
                System.out.println("1. Accelerates");
                System.out.println("2. Brake");
                System.out.println("3. Use Nitrous");
                System.out.println("4. Exit the car");

                if(option == 1){
                    System.out.print("Enter the action: ");
                    option2 = scanner.nextInt();

                    switch(option2){
                        case 1:
                            raceCar.accelerate();
                            break;
                        case 2:
                            raceCar.brake();
                            break;
                        case 3:
                            raceCar.useNitrous();
                            break;
                        case 4:
                            isDriving = false;
                            break;
                        default:
                            continue;
                    }
                }else if(option == 2){
                    System.out.print("Enter the action: ");
                    option2 = scanner.nextInt();

                    switch(option2){
                        case 1:
                            vehicle.accelerate();
                            break;
                        case 2:
                            vehicle.brake();
                            break;
                        case 3:
                            System.out.println("Your vehicle doesnt equip with a feature!");
                            break;
                        case 4:
                            isDriving = false;
                            break;
                        default:
                            continue;
                    }
                }else{
                    System.out.println("Invalid input! Try again");
                }
                

            }

            System.out.print("Do you want to try again?(y/n): ");
            response = scanner.next().toLowerCase();

            if(response.equals("y")){
                isDriving = true;
            }
            else if(response.equals("n")){
                isRunning = false;
            }
            else{
                System.out.println("Invalid! Try again.");
            }

        }while(isRunning);

        System.out.println("Thank you for trying our car!");
        
        scanner.close();
        
    }
}
