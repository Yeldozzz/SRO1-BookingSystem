package com.example.booking;
import java.util.*;

public class BookingSystem {
    private Map<String, Flight> flights = new HashMap<>();

    public void addFlight(Flight f){ flights.put(f.flightNumber, f); }
    public boolean bookTicket(Passenger p, String flightNumber){
        Flight f = flights.get(flightNumber);
        if(f == null) return false;
        return f.addPassenger(p);
    }
    public void cancelTicket(Passenger p, String flightNumber){
        Flight f = flights.get(flightNumber);
        if(f != null) f.removePassenger(p);
    }
    public List<Passenger> getPassengers(String flightNumber){
        Flight f = flights.get(flightNumber);
        return f != null ? f.getPassengers() : Collections.emptyList();
    }
    public List<Passenger> getTopPassengers(int n){
        PriorityQueue<Passenger> pq = new PriorityQueue<>();
        for(Flight f : flights.values()) pq.addAll(f.getPassengers());
        List<Passenger> res = new ArrayList<>();
        for(int i=0;i<n && !pq.isEmpty(); i++) res.add(pq.poll());
        return res;
    }
}
