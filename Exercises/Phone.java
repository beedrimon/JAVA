public class Phone extends Device {
    
    public Phone(String brand){
        super(brand);

    }

    public void makeCall(String contactName){
        System.out.println("Calling " + contactName + " on the " + brand + " phone");
        batteryLevel -= 15;
    }
}
