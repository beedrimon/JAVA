package OnlineStore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

    
    System.out.print("Enter product #1: ");
    String name1 = scanner.nextLine();
    System.out.print("Enter the product's price: ");
    double price1 = scanner.nextDouble();
    scanner.nextLine();
    System.out.print("Enter product #2: ");
    String name2 = scanner.nextLine();
    System.out.print("Enter the product's price: ");
    double price2 = scanner.nextDouble();
    scanner.nextLine();
    System.out.print("Enter product #3: ");
    String name3 = scanner.nextLine();
    System.out.print("Enter the product's price: ");
    double price3 = scanner.nextDouble();
    scanner.nextLine();
    System.out.print("Enter product #4: ");
    String name4 = scanner.nextLine();
    System.out.print("Enter the product's price: ");
    double price4 = scanner.nextDouble();
    scanner.nextLine();
    System.out.print("Enter product #5: ");
    String name5 = scanner.nextLine();
    System.out.print("Enter the product's price: ");
    double price5 = scanner.nextDouble();
    scanner.nextLine();

    System.out.print("Enter your name: ");
    String customerName = scanner.nextLine();

    Product product1 = new Product(name1, price1);
    Product product2 = new Product(name2, price2);
    Product product3 = new Product(name3, price3);
    Product product4 = new Product(name4, price4);
    Product product5 = new Product(name5, price5);

    ShoppingCart shoppingCart = new ShoppingCart(customerName);
    
    shoppingCart.addProduct(product1);
    shoppingCart.addProduct(product2);
    shoppingCart.addProduct(product3);
    shoppingCart.addProduct(product4);
    shoppingCart.addProduct(product5);

    shoppingCart.checkOut();

    scanner.close();
    }
    

}
