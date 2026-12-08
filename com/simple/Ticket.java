package com.simple;

/**
 * Represents a booked ticket in the Train Ticket Booking System.
 * Maps to database table: tickets(pnr PK, username, train_number, status)
 * 
 * OOPs Concepts Demonstrated:
 * 1. Encapsulation: Private instance variables with public access methods.
 * 2. Polymorphism (Method Overloading): Overloaded printTicket() methods and constructors.
 * 3. Polymorphism (Method Overriding): Overriding toString() from the java.lang.Object class.
 */
public class Ticket {

    // OOPs: Encapsulation - Private fields to protect ticket data
    private int pnr;
    private String username;
    private int trainNumber;
    private String status; // "BOOKED" or "CANCELLED"

    // OOPs: Polymorphism (Constructor Overloading) - Default constructor
    public Ticket() {
    }

    // OOPs: Polymorphism (Constructor Overloading) - Parameterized constructor for object instantiation
    public Ticket(int pnr, String username, int trainNumber, String status) {
        this.pnr = pnr;
        this.username = username;
        this.trainNumber = trainNumber;
        this.status = status;
    }

    // OOPs: Encapsulation - Public Getters and Setters
    public int getPnr() {
        return pnr;
    }

    public void setPnr(int pnr) {
        this.pnr = pnr;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(int trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // OOPs: Polymorphism (Method Overloading) - Version 1: Standard ticket format
    public void printTicket() {
        System.out.println("----------------------------------------");
        System.out.println("PNR: " + pnr);
        System.out.println("Passenger: " + username);
        System.out.println("Train No: " + trainNumber);
        System.out.println("Status: " + status);
        System.out.println("----------------------------------------");
    }

    // OOPs: Polymorphism (Method Overloading) - Version 2: Detailed ticket format with train details
    public void printTicket(String trainName, double fare) {
        System.out.println("----------------------------------------");
        System.out.println("PNR: " + pnr);
        System.out.println("Passenger: " + username);
        System.out.println("Train: " + trainName + " (#" + trainNumber + ")");
        System.out.println("Fare: Rs." + fare);
        System.out.println("Status: " + status);
        System.out.println("----------------------------------------");
    }

    // OOPs: Polymorphism (Method Overriding) - Custom string representation of the Ticket object
    @Override
    public String toString() {
        return "Ticket [PNR=" + pnr + ", User=" + username + ", Train=" + trainNumber + ", Status=" + status + "]";
    }
}

