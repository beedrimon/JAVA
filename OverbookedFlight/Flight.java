package OverbookedFlight;

public class Flight {
    private String flightNumber;
    private Passenger[] manifest;
    private int passengerCount;

    Flight(String flightNumber){
        this.flightNumber = flightNumber;
        this.manifest = new Passenger[3];
        this.passengerCount = 0;
    }

    public void boardPassenger(Passenger passenger){
        if(passengerCount < 3){
            manifest[passengerCount] = passenger; 
            passengerCount++;
            System.out.println(passenger.getName() + " has boarded the flight.");
        }else{
            System.out.println(passenger.getName() + " could not board. The flight is overbooked!");
        }
    }

    public void showManifest(){
        for(int i = 0 ; i < passengerCount ; i++){
            System.out.println(flightNumber + " - " + manifest[i].getName() + " - " + manifest[i].getTicket());
        }
    }
}
