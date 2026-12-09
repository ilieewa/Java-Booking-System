
import java.util.Scanner;

public class FlightBooking implements Booking {

    private String customerName;
    private String destination;

    @Override
    public void enterDetails(Scanner input) {

        System.out.print("Enter customer name: ");
        customerName = input.nextLine();

        System.out.print("Enter destination: ");
        destination = input.nextLine();
    }

    @Override
    public void confirmBooking() {

        System.out.println("\nFlight Booking Confirmed!");
        System.out.println("Customer: " + customerName);
        System.out.println("Destination: " + destination);
    }
}
