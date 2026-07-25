import java.util.Scanner;

public class Compound {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int time;
        double amount;

        System.out.print("Enter the principal amount: P");
        principal = scanner.nextDouble();
        System.out.print("Enter the interest rate: ");
        rate = scanner.nextDouble() / 100;
        System.out.print("Enter the number of times compounded per year: ");
        timesCompounded = scanner.nextInt();
        System.out.print("Enter the number of years: ");
        time = scanner.nextInt();

        amount = principal * Math.pow(1 + rate/timesCompounded, timesCompounded * time);
        System.out.printf("The amount after %d year/s is: P%.2f", time, amount);

        scanner.close();
    }
}
