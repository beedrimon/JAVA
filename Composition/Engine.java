package Composition;

public class Engine{
    private String type;
    private int horsepower;

    Engine(String type, int horsepower){
        this.type = type;
        this.horsepower = horsepower;
    }

    public void start(){
        System.out.println(type + " engine roars to life with " + horsepower + " HP!");
    }
}