package WeatherStation;

public class SecondSensor implements WeatherSensor {
    private double currentHumidity;

    SecondSensor(double currentHumidity){
        this.currentHumidity = currentHumidity;
    }

    @Override
    public String getSensorName(){
        return "Hygrometer";
    }

    @Override
    public double getReading(){
        return currentHumidity;
    }

    public void humidityReport(){
        if(currentHumidity > 0 && currentHumidity <= 30){
            System.out.println("Parched air; can cause static shock, dry skin, and irritated airways.");
        }else if(currentHumidity > 30 && currentHumidity <= 50){
            System.out.println("Ideal range for human skin comfort and indoor health.");
        }else if(currentHumidity > 50 && currentHumidity <= 60){
            System.out.println("Noticeable moisture; generally acceptable indoors, but upper limit for comfort.");
        }else if(currentHumidity > 60 && currentHumidity <= 70){
            System.out.println("Sticky feel; air feels heavy, and indoor mold growth can start.");
        }else if(currentHumidity > 70 && currentHumidity <= 100){
            System.out.println("Heavy air; promotes rapid condensation, mold, and frequent precipitation like current local conditions.");
        }
    }
}
