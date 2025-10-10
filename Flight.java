package com.example.booking;
import java.util.ArrayList;
import java.util.List;

public class Flight {
    String flightNumber;
    String departure, destination;
    int capacity;
    List<Passenger> passengers = new ArrayList<>();

    public Flight(String flightNumber, String departure, String destination, int capacity){
        this.flightNumber = flightNumber; this.departure = departure; this.destination = destination; this.capacity = capacity;
    }
    public boolean addPassenger(Passenger p){
        if(passengers.size() < capacity){ passengers.add(p); return true; }
        return false;
    }
    public void removePassenger(Passenger p){ passengers.remove(p); }
    public List<Passenger> getPassengers(){ return passengers; }
}
