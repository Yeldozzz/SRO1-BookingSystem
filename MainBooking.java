package com.example.booking;
public class MainBooking {
    public static void main(String[] args){
        BookingSystem bs = new BookingSystem();
        Flight f = new Flight("KZ101","ALA","NQZ",2);
        bs.addFlight(f);
        Passenger p1 = new Passenger(1,"Eldos","P001",120);
        Passenger p2 = new Passenger(2,"Dana","P002",90);
        bs.bookTicket(p1,"KZ101");
        bs.bookTicket(p2,"KZ101");
        System.out.println("Passengers: " + bs.getPassengers("KZ101"));
        System.out.println("Top: " + bs.getTopPassengers(1));
    }
}
