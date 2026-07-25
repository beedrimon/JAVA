public class RaceCar extends Vehicle {

    public RaceCar(String brand){
        super(brand);
    }
    
    @Override
    public void accelerate(){
        speed += 30;
        System.out.println(brand + " revs the engine hard. Speed is now " + speed);

        if(speed >= 200){
            System.out.println("Becareful! You exceeds the speed limit");
        }
    }

    public void useNitrous(){
        speed += 50;
        System.out.println("Bro's like flash. Speed now is " + speed);
        
        if(speed >= 200){
            System.out.println("Becareful! You exceeds the speed limit");
        }
    }


}
