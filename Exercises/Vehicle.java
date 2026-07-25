public class Vehicle {
    String brand;
    int speed;

    public Vehicle(String brand){
        this.brand = brand;
        speed = 0;
    }

    public void accelerate(){
        speed += 10;
        System.out.println(brand + " accelerates. Speed is now " + speed);

        if(speed >= 100){
            System.out.println("Becareful! You exceeds the speed limit");
        }
    }

    public void brake(){
        if(speed <= 0){
            System.out.println("You are already stopped.");
        }
        else{
            speed -= 10;
            System.out.println(brand + " hit the brakes. Speed is now " + speed);

        }
    }
}
