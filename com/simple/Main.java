package com.simple;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n==========================================");
            System.out.println("   TRAIN TICKET BOOKING SYSTEM (TERMINAL) ");
            System.out.println("==========================================");
            System.out.println("1. Admin Login");
            System.out.println("2. Passenger Login");
            System.out.println("3. Register New Passenger");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    login("Admin");
                    break;
                case 2:
                    login("Passenger");
                    break;
                case 3:
                    registerPassenger();
                    break;
                case 4:
                    System.out.println("Thank you for using the Train Booking System. Goodbye!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Please enter 1, 2, 3, or 4.");
            }
        }
    }

    private static void registerPassenger() {
        System.out.println("\n--- REGISTER NEW PASSENGER ---");
        System.out.print("Choose a Username: ");
        String username = scanner.nextLine().trim();

        if (username.isEmpty()) {
            System.out.println("Username cannot be empty!");
            return;
        }

        System.out.print("Choose a Password: ");
        String password = scanner.nextLine().trim();

        if (password.isEmpty()) {
            System.out.println("Password cannot be empty!");
            return;
        }

        String insertUserSql = "INSERT INTO users (username, password, role) VALUES (?, ?, 'Passenger')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertUserSql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                User newUser = new User(username, password, "Passenger");
                System.out.println("\nRegistration Successful! Account created for: " + newUser.getUsername());
                System.out.println("You can now log in using Option 2 (Passenger Login).");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("\nRegistration Failed: Username '" + username + "' is already taken! Please choose a different username.");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("\nRegistration Failed: Username '" + username + "' is already taken! Please choose a different username.");
            } else {
                System.out.println("Database Error during registration: " + e.getMessage());
            }
        }
    }

    private static void login(String requiredRole) {
        System.out.println("\n--- " + requiredRole.toUpperCase() + " LOGIN ---");
        System.out.print("Enter Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine().trim();

        String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND LOWER(role) = LOWER(?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.setString(3, requiredRole);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role")
                    );

                    System.out.println("\nLogin Successful! Welcome, " + user.getUsername() + " (" + user.getRole() + ")");

                    if ("Admin".equalsIgnoreCase(user.getRole())) {
                        adminMenu(user);
                    } else {
                        passengerMenu(user.getUsername());
                    }
                } else {
                    System.out.println("Login Failed! Invalid credentials or you do not have " + requiredRole + " privileges.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error during login: " + e.getMessage());
        }
    }

    private static void adminMenu(User adminUser) {
        boolean inAdminSession = true;

        while (inAdminSession) {
            System.out.println("\n------------------------------------------");
            System.out.println("               ADMIN MENU                 ");
            System.out.println("------------------------------------------");
            System.out.println("1. Add New Train");
            System.out.println("2. View All Trains");
            System.out.println("3. Logout");
            System.out.print("Enter your choice (1-3): ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    addNewTrain();
                    break;
                case 2:
                    searchTrains();
                    break;
                case 3:
                    System.out.println("Admin logged out successfully.");
                    inAdminSession = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please choose 1, 2, or 3.");
            }
        }
    }

    private static void addNewTrain() {
        System.out.println("\n--- ADD NEW TRAIN ---");
        System.out.print("Enter Train Number: ");
        int trainNumber = readIntInput();
        if (trainNumber <= 0) {
            System.out.println("Invalid Train Number!");
            return;
        }

        System.out.print("Enter Train Name: ");
        String trainName = scanner.nextLine().trim();

        System.out.print("Enter Source Station: ");
        String source = scanner.nextLine().trim();

        System.out.print("Enter Destination Station: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Enter Total Available Seats: ");
        int seats = readIntInput();
        if (seats < 0) {
            System.out.println("Seats cannot be negative!");
            return;
        }

        System.out.print("Enter Ticket Price: ");
        double price = readDoubleInput();
        if (price < 0) {
            System.out.println("Price cannot be negative!");
            return;
        }

        Train newTrain = new Train(trainNumber, trainName, source, destination, seats, price);

        String insertSql = "INSERT INTO trains (train_number, train_name, source, destination, available_seats, ticket_price) " +
                           "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertSql)) {

            stmt.setInt(1, newTrain.getTrainNumber());
            stmt.setString(2, newTrain.getTrainName());
            stmt.setString(3, newTrain.getSource());
            stmt.setString(4, newTrain.getDestination());
            stmt.setInt(5, newTrain.getAvailableSeats());
            stmt.setDouble(6, newTrain.getTicketPrice());

            stmt.executeUpdate();
            System.out.println("\nTrain added successfully to the database!");
            newTrain.displayDetails();

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: Train #" + trainNumber + " already exists in the system!");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Error: Train #" + trainNumber + " already exists in the system!");
            } else {
                System.out.println("Database Error (addNewTrain): " + e.getMessage());
            }
        }
    }

    private static void passengerMenu(String loggedInUsername) {
        boolean inPassengerSession = true;

        while (inPassengerSession) {
            System.out.println("\n------------------------------------------");
            System.out.println("       PASSENGER MENU (" + loggedInUsername + ")       ");
            System.out.println("------------------------------------------");
            System.out.println("1. View All Trains");
            System.out.println("2. Search Trains by Route");
            System.out.println("3. Book Ticket");
            System.out.println("4. Check Ticket Status (by PNR)");
            System.out.println("5. Cancel Ticket");
            System.out.println("6. Logout");
            System.out.print("Enter your choice (1-6): ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    searchTrains();
                    break;
                case 2:
                    System.out.print("Enter Source Station: ");
                    String source = scanner.nextLine().trim();
                    System.out.print("Enter Destination Station: ");
                    String destination = scanner.nextLine().trim();

                    searchTrains(source, destination);
                    break;
                case 3:
                    bookTicket(loggedInUsername);
                    break;
                case 4:
                    checkTicketStatus();
                    break;
                case 5:
                    cancelTicket(loggedInUsername);
                    break;
                case 6:
                    System.out.println("Passenger logged out successfully.");
                    inPassengerSession = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            }
        }
    }

    public static void searchTrains() {
        String sql = "SELECT * FROM trains";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n----------------- ALL AVAILABLE TRAINS -----------------");
            boolean found = false;

            while (rs.next()) {
                found = true;
                Train train = new Train(
                    rs.getInt("train_number"),
                    rs.getString("train_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getInt("available_seats"),
                    rs.getDouble("ticket_price")
                );

                train.displayDetails();
            }

            if (!found) {
                System.out.println("No trains currently available in the database.");
            }
            System.out.println("--------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Database Error (searchTrains): " + e.getMessage());
        }
    }

    public static void searchTrains(String source, String destination) {
        String sql = "SELECT * FROM trains WHERE LOWER(source) = LOWER(?) AND LOWER(destination) = LOWER(?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, source);
            stmt.setString(2, destination);

            try (ResultSet rs = stmt.executeQuery()) {
                System.out.println("\n--- TRAINS FROM " + source.toUpperCase() + " TO " + destination.toUpperCase() + " ---");
                boolean found = false;

                while (rs.next()) {
                    found = true;
                    Train train = new Train(
                        rs.getInt("train_number"),
                        rs.getString("train_name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getInt("available_seats"),
                        rs.getDouble("ticket_price")
                    );

                    train.displayDetails();
                }

                if (!found) {
                    System.out.println("No trains found for route: " + source + " -> " + destination);
                }
                System.out.println("--------------------------------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Database Error (searchTrains by route): " + e.getMessage());
        }
    }

    private static void bookTicket(String loggedInUsername) {
        System.out.println("\n--- BOOK TICKET ---");
        System.out.print("Enter Train Number: ");
        int trainNumber = readIntInput();

        if (trainNumber <= 0) {
            System.out.println("Invalid Train Number!");
            return;
        }

        String checkTrainSql = "SELECT * FROM trains WHERE train_number = ?";
        String updateSeatsSql = "UPDATE trains SET available_seats = available_seats - 1 WHERE train_number = ?";
        String insertTicketSql = "INSERT INTO tickets (username, train_number, status) VALUES (?, ?, 'Confirmed')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkTrainSql)) {

            checkStmt.setInt(1, trainNumber);

            try (ResultSet rs = checkStmt.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("Error: Train #" + trainNumber + " not found!");
                    return;
                }

                Train train = new Train(
                    rs.getInt("train_number"),
                    rs.getString("train_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getInt("available_seats"),
                    rs.getDouble("ticket_price")
                );

                if (train.getAvailableSeats() <= 0) {
                    System.out.println("Sorry, no seats available on " + train.getTrainName() + "!");
                    return;
                }

                try (PreparedStatement updateStmt = conn.prepareStatement(updateSeatsSql)) {
                    updateStmt.setInt(1, trainNumber);
                    updateStmt.executeUpdate();
                }

                int generatedPnr = -1;
                try (PreparedStatement insertStmt = conn.prepareStatement(insertTicketSql, Statement.RETURN_GENERATED_KEYS)) {
                    insertStmt.setString(1, loggedInUsername);
                    insertStmt.setInt(2, trainNumber);
                    insertStmt.executeUpdate();

                    try (ResultSet generatedKeys = insertStmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            generatedPnr = generatedKeys.getInt(1);
                        }
                    }
                }

                Ticket ticket = new Ticket(generatedPnr, loggedInUsername, trainNumber, "Confirmed");

                System.out.println("\n>>> TICKET BOOKED SUCCESSFULLY! <<<");
                ticket.printTicket(train.getTrainName(), train.getTicketPrice());
            }

        } catch (SQLException e) {
            System.out.println("Database Error (bookTicket): " + e.getMessage());
        }
    }

    private static void checkTicketStatus() {
        System.out.println("\n--- CHECK TICKET STATUS ---");
        System.out.print("Enter PNR Number: ");
        int pnr = readIntInput();

        if (pnr <= 0) {
            System.out.println("Invalid PNR Number!");
            return;
        }

        String sql = "SELECT * FROM tickets WHERE pnr = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pnr);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Ticket ticket = new Ticket(
                        rs.getInt("pnr"),
                        rs.getString("username"),
                        rs.getInt("train_number"),
                        rs.getString("status")
                    );

                    System.out.println("\nTicket Details Found:");
                    ticket.printTicket();
                } else {
                    System.out.println("No ticket found with PNR: " + pnr);
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error (checkTicketStatus): " + e.getMessage());
        }
    }

    private static void cancelTicket(String loggedInUsername) {
        System.out.println("\n--- CANCEL TICKET ---");
        System.out.print("Enter PNR Number to cancel: ");
        int pnr = readIntInput();

        if (pnr <= 0) {
            System.out.println("Invalid PNR Number!");
            return;
        }

        String checkTicketSql = "SELECT * FROM tickets WHERE pnr = ? AND username = ?";
        String updateTicketSql = "UPDATE tickets SET status = 'Cancelled' WHERE pnr = ?";
        String updateSeatsSql = "UPDATE trains SET available_seats = available_seats + 1 WHERE train_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkTicketSql)) {

            checkStmt.setInt(1, pnr);
            checkStmt.setString(2, loggedInUsername);

            try (ResultSet rs = checkStmt.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("No ticket found with PNR " + pnr + " registered under your account (" + loggedInUsername + ").");
                    return;
                }

                String status = rs.getString("status");
                int trainNumber = rs.getInt("train_number");

                if ("Cancelled".equalsIgnoreCase(status)) {
                    System.out.println("Ticket with PNR " + pnr + " is already Cancelled.");
                    return;
                }

                try (PreparedStatement updateTicketStmt = conn.prepareStatement(updateTicketSql)) {
                    updateTicketStmt.setInt(1, pnr);
                    updateTicketStmt.executeUpdate();
                }

                try (PreparedStatement updateSeatsStmt = conn.prepareStatement(updateSeatsSql)) {
                    updateSeatsStmt.setInt(1, trainNumber);
                    updateSeatsStmt.executeUpdate();
                }

                System.out.println("\nTicket with PNR " + pnr + " has been successfully CANCELLED.");
                System.out.println("1 seat has been restored to Train #" + trainNumber + ".");
            }

        } catch (SQLException e) {
            System.out.println("Database Error (cancelTicket): " + e.getMessage());
        }
    }

    private static int readIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double readDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }
}
