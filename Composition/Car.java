package Composition;

public class Car {
    private String model;
    private Engine engine;

    Car(String model, String type, int horsepower){
        this.model = model;
        this.engine = new Engine(type, horsepower);
    }

    public void startCar(){
        System.out.println("Starting the " + model + "...");
        engine.start();
    }
}
