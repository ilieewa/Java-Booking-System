import java.util.Scanner;

public class HotelBooking implements Booking {
    private String customerName;
    private int nights;

    @Override
    public void enterDetails(Scanner input) {
        System.out.print("Enter customer name: ");
        customerName = input.nextLine();

        if (customerName.trim().isEmpty()) {
            System.out.println("Name cannot be empty. Setting default name: Guest");
            customerName = "Guest";
        }

        System.out.print("Enter number of nights: ");
        nights = input.nextInt();
        input.nextLine();

        if (nights <= 0) {
            System.out.println("Number of nights must be at least 1. Setting to 1.");
            nights = 1;
        }
    }

    @Override
    public void confirmBooking() {
        System.out.println("\nHotel Booking Confirmed!");
        System.out.println("Customer: " + customerName);
        System.out.println("Number of Nights: " + nights);
    }
}
