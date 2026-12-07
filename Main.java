import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // تعريف الأوبجكت في بداية main
        HotelBooking hotel = new HotelBooking();

        System.out.println("Welcome to Smart Booking System");
        System.out.println("1. Hotel Booking");
        System.out.println("2. Flight Booking");
        System.out.println("3. Cinema Booking");
        System.out.print("Enter your choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            hotel.enterDetails(input);
            hotel.confirmBooking();
        } else if (choice == 2) {

        } else if (choice == 3) {
        } else {
            System.out.println("Invalid choice.");
        }

        input.close();
    }
}
