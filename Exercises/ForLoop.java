import java.util.Scanner;

public class ForLoop{
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        
        /*int max;
        int i;

        System.out.print("Enter how many times you want to loop: ");
        max = scanner.nextInt();

        for(i = 1 ; i <= max ; i++ ){
            System.out.println("Iloveyou mwamwa");
            Thread.sleep(500);
        }

        */

        int column;
        int rows;
        char symbols;

        System.out.print("Enter the column: ");
        column = scanner.nextInt();

        System.out.print("Enter the rows: ");
        rows = scanner.nextInt();

        System.out.print("Enter the symbols: ");
        symbols = scanner.next().charAt(0);

        for(int i = 0 ; i < rows ; i++){
            for(int j = 0 ; j < column ; j++){
                System.out.print(symbols);
            }
            System.out.println();
        }

        scanner.close();
    }
}