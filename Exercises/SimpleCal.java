import java.util.Scanner;

public class SimpleCal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("----Simple Calculator Program----");
        System.out.print("Enter the first number: ");
        double num1 = input.nextDouble();
        System.out.print("Enter the second number: ");
        double num2 = input.nextDouble();
        System.out.print("Enter an operator (+,-,*,/): ");
        char operator = input.next().charAt(0);
        double total;

        switch(operator){
            case '+':
                total = num1 + num2;
                System.out.printf("%.2f %c %.2f = %.2f", num1, operator, num2, total);
                break;
            case '-':
                total = num1 - num2;
                System.out.printf("%.2f %c %.2f = %.2f", num1, operator, num2, total);
                break;
            case '*':
                total = num1 * num2;
                System.out.printf("%.2f %c %.2f = %.2f", num1, operator, num2, total);
                break;
            case '/':
                if(num2!=0){
                    total = num1 / num2;
                    System.out.printf("%.2f %c %.2f = %.2f", num1, operator, num2, total);
                }else{
                    System.out.println("The divisor must not be zero (undefined).");
                }
                break;
            default:
                System.out.println("Enter a valid operator!");
        }


        input.close();
    }
}
