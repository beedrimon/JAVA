package OnlineStore;

public class ShoppingCart {
    private String customerName;
    private Product[] items;
    private int itemCount;

    ShoppingCart(String customerName){
        this.customerName = customerName;
        this.items = new Product[4];
        this.itemCount = 0;
    }

    public void addProduct(Product product){
        if(itemCount < 4){
            items[itemCount] = product;
            itemCount++;
            System.out.println(product.getName() + " was added to the cart.");
        }
        else{
            System.out.println("Cart is full! Cannot add " + product.getName());
        }
    }

    public void checkOut(){
        double total = 0;
        System.out.println(customerName + "'s Receipt");
        for(int i = 0 ; i < itemCount ; i++){
            System.out.println(items[i].getName() + " - P" + items[i].getPrice());
            total += items[i].getPrice();
        }
        System.out.println("Your final total is: P" + total);
    }
}
