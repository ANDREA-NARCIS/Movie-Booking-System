package com.movie;

import com.movie.entity.*;
import com.movie.service.MovieBookingService;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MovieBookingService service = new MovieBookingService();

    public static void main(String[] args) {

        System.out.println("🎬 Welcome to the Movie Booking System 🎬");

        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Movie");
            System.out.println("2. Add Theater");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Tickets by Movie");
            System.out.println("5. Check Available Seats");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addMovie();
                case 2 -> addTheater();
                case 3 -> bookTicket();
                case 4 -> viewTicketsByMovie();
                case 5 -> checkAvailableSeats();
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }

        scanner.close();
    }

    private static void addMovie() {
        System.out.print("Enter Movie Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Genre: ");
        String genre = scanner.nextLine();
        Movie movie = new Movie(name, genre);
        service.addMovie(movie);
        System.out.println("✅ Movie added successfully!");
    }

    private static void addTheater() {
        System.out.print("Enter Theater Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Total Seats: ");
        int seats = Integer.parseInt(scanner.nextLine());

        Theater theater = new Theater(name, seats);

        // Link movies to theater
        System.out.println("Add movies to this theater? (y/n)");
        String ans = scanner.nextLine();
        if (ans.equalsIgnoreCase("y")) {
            System.out.print("Enter Movie ID to add (comma-separated for multiple): ");
            String[] movieIds = scanner.nextLine().split(",");
            for (String idStr : movieIds) {
                try {
                    Long id = Long.parseLong(idStr.trim());
                    Movie movie = service.getMovieById(id);
                    if (movie != null) {
                        theater.getMovies().add(movie);
                        movie.getTheaters().add(theater);
                    } else {
                        System.out.println("⚠ Movie with ID " + id + " not found.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("⚠ Invalid ID: " + idStr);
                }
            }
        }

        service.addTheater(theater);
        System.out.println("✅ Theater added successfully!");
    }

    private static void bookTicket() {
        System.out.print("Enter Movie ID: ");
        Long movieId = Long.parseLong(scanner.nextLine());
        Movie movie = service.getMovieById(movieId);
        if (movie == null) {
            System.out.println("⚠ Movie not found.");
            return;
        }

        System.out.println("Theaters showing this movie:");
        for (Theater t : movie.getTheaters()) {
            System.out.println("ID: " + t.getId() + ", Name: " + t.getName() +
                               ", Available Seats: " + service.getAvailableSeats(t.getId()));
        }

        System.out.print("Enter Theater ID: ");
        Long theaterId = Long.parseLong(scanner.nextLine());
        Theater theater = service.getTheaterById(theaterId);
        if (theater == null || !theater.getMovies().contains(movie)) {
            System.out.println("⚠ Invalid theater for this movie.");
            return;
        }

        System.out.print("Enter Seat Number: ");
        String seatNumber = scanner.nextLine();

        Ticket ticket = new Ticket(seatNumber, theater, movie);
        service.bookTicket(ticket);
        System.out.println("🎟 Ticket booked successfully!");
    }

    private static void viewTicketsByMovie() {
        System.out.print("Enter Movie ID: ");
        Long movieId = Long.parseLong(scanner.nextLine());
        List<Ticket> tickets = service.getTicketsByMovie(movieId);
        System.out.println("Tickets booked for Movie ID " + movieId + ": " + tickets.size());
        for (Ticket t : tickets) {
            System.out.println("Seat: " + t.getSeatNumber() + ", Theater: " + t.getTheater().getName());
        }
    }

    private static void checkAvailableSeats() {
        System.out.print("Enter Theater ID: ");
        Long theaterId = Long.parseLong(scanner.nextLine());
        int available = service.getAvailableSeats(theaterId);
        System.out.println("Available seats in Theater ID " + theaterId + ": " + available);
    }
}