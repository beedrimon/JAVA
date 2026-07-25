public class Device {
    String brand;
    int batteryLevel;


    public Device(String brand){
        this.brand = brand;
        batteryLevel = 100;
    }

    public void charge(){
        batteryLevel = 100;
        System.out.println(brand + " is fully charged!");
    }

    public void checkBattery(){
        System.out.println(brand + " battery at " + batteryLevel + "%");
    }
}
