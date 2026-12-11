import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Smart Booking System");
        System.out.println("1. Hotel Booking");
        System.out.println("2. Flight Booking");
        System.out.println("3. Cinema Booking");
        System.out.print("Enter your choice: ");

        int choice = input.nextInt();
        input.nextLine();

                // Polymorphism
        Booking booking = null;

        if (choice == 1) {
            booking = new HotelBooking();

        } else if (choice == 2) {
            booking = new FlightBooking();

        } else if (choice == 3) {
            booking = new CinemaBooking();

        } else {
            System.out.println("Invalid choice.");
        }

        if (booking != null) {
            booking.enterDetails(input);
            booking.confirmBooking();
        }

        input.close();
    }
}
