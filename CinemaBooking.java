
import java.util.Scanner;

public class CinemaBooking implements Booking {

    private String customerName;
    private String movieName;
    private int numberOfTickets;

    @Override
    public void enterDetails(Scanner input) {

        System.out.print("Enter customer name: ");
        customerName = input.nextLine();

        System.out.print("Enter movie name: ");
        movieName = input.nextLine();

        System.out.print("Enter number of tickets: ");
        numberOfTickets = input.nextInt();
        input.nextLine();
    }

    @Override
    public void confirmBooking() {

        System.out.println("\nCinema Booking Confirmed!");
        System.out.println("Customer: " + customerName);
        System.out.println("Movie: " + movieName);
        System.out.println("Number of Tickets: " + numberOfTickets);
    }
}

