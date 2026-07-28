package OverbookedFlight;

public class Passenger {
    private String name;
    private String ticketClass;

    Passenger(String name, String ticketClass){
        this.name = name;
        this.ticketClass = ticketClass;
    }

    public String getName(){
        return name;
    }

    public String getTicket(){
        return ticketClass;
    }
}
