package WeatherStation;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isRunning = true;

        do{
            System.out.println("-----Weather Sensor-----");
            System.out.print("Enter your location: ");
            String location = sc.nextLine();

            WeatherStation station = new WeatherStation(location);

            System.out.print("Enter your locations temperature: ");
            double currentTemp = sc.nextDouble();
        
            TemperatureSensor temp = new TemperatureSensor(currentTemp);
            

            System.out.print("Enter your locations humidity level: ");
            double currentHumidity = sc.nextDouble();
            sc.nextLine();
            
            SecondSensor humidity = new SecondSensor(currentHumidity);

            station.addSensor(temp);
            station.addSensor(humidity);

            station.displayReport();

            System.out.println("-----Weather Description-----");
            temp.tempReport();
            humidity.humidityReport();

            while(true){
                System.out.print("\nDo you want to try again?(y/n): ");
                String response = sc.nextLine().toLowerCase();
                
                if(response.equals("y")){
                    isRunning = true;
                    break;
                }else if(response.equals("n")){
                    isRunning = false;
                    break;
                }else{
                    continue;
                }
            }
            
        }while(isRunning);
       

        sc.close();
    }
}
