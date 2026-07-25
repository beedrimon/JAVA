import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your brand phone: ");
        String brand = scanner.next();
        
        scanner.nextLine();

        Phone phone = new Phone(brand);

        System.out.print("Enter the person you want to call: ");
        String person = scanner.nextLine();
        
        phone.makeCall(person);
        phone.checkBattery();
        phone.charge();
        phone.checkBattery();
        scanner.close();
    }
}
