package WeatherStation;

public class TemperatureSensor implements WeatherSensor {
    private double currentTemp;

    TemperatureSensor(double currentTemp){
        this.currentTemp = currentTemp;
    }

    @Override
    public String getSensorName(){
        return "Thermometer";
    }

    @Override
    public double getReading(){
        return currentTemp;
    }

    public void tempReport(){
        if(currentTemp <= 0){
            System.out.println("Freezing cold. Heavy Snow and frost might occur.");
        }else if(currentTemp > 0 && currentTemp <= 10){
            System.out.println("Very cold outside. Heavy jackets, gloves, and warm hats are required.");
        }else if(currentTemp > 10 && currentTemp <= 18){
            System.out.println("Cool. Light sweaters or jackets keep you comfortable.");
        }else if(currentTemp > 18 && currentTemp <= 24){
            System.out.println("Mild and comfortable. Ideal room or outdoor weather.");
        }else if(currentTemp > 24 && currentTemp <= 29){
            System.out.println("Warm. Light and airy clothing feels best.");
        }else if(currentTemp > 29 && currentTemp <= 38){
            System.out.println("Hot. Air conditioning or cooling fans are needed; high sun exposure.");
        }else if(currentTemp > 38){
            System.out.println("Extremely hot or scorching. Heat advisories apply; stay hydrated indoors.");
        }
    }
}
