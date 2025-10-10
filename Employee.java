package com.example.booking;
public class Employee extends Person {
    private String role;
    private double salary;
    public Employee(int id, String name, String role, double salary){
        super(id, name); this.role = role; this.salary = salary;
    }
}
