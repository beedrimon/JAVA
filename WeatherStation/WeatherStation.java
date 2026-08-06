package WeatherStation;

import java.util.ArrayList;

public class WeatherStation {
    private String location;
    private ArrayList<WeatherSensor> sensors;

    WeatherStation(String location){
        this.location =location;
        this.sensors = new ArrayList<>();
    }

    public void addSensor(WeatherSensor sensor){
        sensors.add(sensor);
        System.out.println("New sensor added to " + location);
    }

    public void displayReport(){
        System.out.println("---Weather Report for " + location + "---");
        for(int i = 0 ; i < sensors.size() ; i++ ){
            WeatherSensor sensor = sensors.get(i);

            System.out.println(sensor.getSensorName() + " : " +sensor.getReading());
        }

        
    }
}
