package com.example.booking;
public class Passenger extends Person implements Comparable<Passenger>{
    private String passportNumber;
    private int loyaltyPoints;
    public Passenger(int id, String name, String passportNumber, int loyaltyPoints){
        super(id, name); this.passportNumber = passportNumber; this.loyaltyPoints = loyaltyPoints;
    }
    public int getLoyaltyPoints(){ return loyaltyPoints; }
    @Override
    public int compareTo(Passenger o){ return Integer.compare(o.loyaltyPoints, this.loyaltyPoints); }
    @Override public String toString(){ return super.toString() + " pts=" + loyaltyPoints; }
}
