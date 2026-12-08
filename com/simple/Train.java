package com.simple;

/**
 * Represents a train in the Train Ticket Booking System.
 * Maps to database table: trains(train_number PK, train_name, source, destination, available_seats, ticket_price)
 * 
 * OOPs Concepts Demonstrated:
 * 1. Encapsulation: Private data members accessed via public getters and setters.
 * 2. Polymorphism (Method Overloading): Overloaded displayDetails() methods and constructors.
 * 3. Polymorphism (Method Overriding): Overriding toString() from the java.lang.Object class.
 */
public class Train {

    // OOPs: Encapsulation - Private fields protect data integrity
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private int availableSeats;
    private double ticketPrice;

    // OOPs: Polymorphism (Constructor Overloading) - Default constructor
    public Train() {
    }

    // OOPs: Polymorphism (Constructor Overloading) - Parameterized constructor for object instantiation
    public Train(int trainNumber, String trainName, String source, String destination, int availableSeats, double ticketPrice) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.availableSeats = availableSeats;
        this.ticketPrice = ticketPrice;
    }

    // OOPs: Encapsulation - Public Getters and Setters
    public int getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(int trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String getTrainName() {
        return trainName;
    }

    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    // OOPs: Polymorphism (Method Overloading) - Version 1: Standard display format
    public void displayDetails() {
        System.out.println("Train #" + trainNumber + " | " + trainName + 
                           " | Route: " + source + " -> " + destination + 
                           " | Seats: " + availableSeats + 
                           " | Price: Rs." + ticketPrice);
    }

    // OOPs: Polymorphism (Method Overloading) - Version 2: Display with custom header
    public void displayDetails(String header) {
        System.out.println("=== " + header + " ===");
        displayDetails();
    }

    // OOPs: Polymorphism (Method Overriding) - Custom string representation of the Train object
    @Override
    public String toString() {
        return "Train #" + trainNumber + ": " + trainName + " (" + source + " to " + destination + ")";
    }
}

