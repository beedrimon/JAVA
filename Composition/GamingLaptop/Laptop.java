package Composition.GamingLaptop;

public class Laptop {
    private String brand;
    private Battery battery;

    Laptop(String brand, int batteryCapacity){
        this.brand = brand;
        this.battery = new Battery(batteryCapacity);
    }

    public void playGame(int amount){
        System.out.println("Booting up a heavy game on the " + brand + " laptop...");
        battery.drain(amount);
    }
}
