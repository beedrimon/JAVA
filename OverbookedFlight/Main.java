package OverbookedFlight;

public class Main {
    public static void main(String[] args) {
        Passenger passenger1 = new Passenger("Sam", "Economy");
        Passenger passenger2 = new Passenger("Wilson", "Business");
        Passenger passenger3 = new Passenger("Nicole", "First Class");
        Passenger passenger4 = new Passenger("Kiki", "Premium Economy");

        Flight flight = new Flight("Oceanic 815");
        Flight flight1 = new Flight("Watusi 115");

        flight.boardPassenger(passenger1);
        flight.boardPassenger(passenger2);
        flight.boardPassenger(passenger3);
        flight.boardPassenger(passenger4);
        flight.showManifest();

        flight1.boardPassenger(passenger4);
        flight1.showManifest();
    }
}
