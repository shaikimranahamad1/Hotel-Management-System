import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Hotel hotel = new Hotel();
            while (true) {
                System.out.println("\n================================");
                System.out.println("    HOTEL MANAGEMENT SYSTEM");
                System.out.println("================================");
                System.out.println("1. View All Rooms\n2. View Available Rooms\n3. Book a Room\n4. View Booking Details\n5. Checkout and Generate Bill\n0. Exit");
                System.out.print("Enter your choice: ");
                if (!sc.hasNextLine()) return;
                try {
                    int choice = Integer.parseInt(sc.nextLine().trim());
                    switch (choice) {
                        case 1: hotel.viewAllRooms(); break;
                        case 2: hotel.viewAvailableRooms(); break;
                        case 3:
                            System.out.print("Enter customer name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter phone number: ");
                            String phone = sc.nextLine().trim();
                            System.out.print("Enter room number: ");
                            int roomNumber = Integer.parseInt(sc.nextLine().trim());
                            System.out.print("Enter number of nights: ");
                            int days = Integer.parseInt(sc.nextLine().trim());
                            hotel.bookRoom(name, phone, roomNumber, days);
                            break;
                        case 4: hotel.viewBookings(); break;
                        case 5:
                            System.out.print("Enter booking ID: ");
                            hotel.checkout(Integer.parseInt(sc.nextLine().trim()));
                            break;
                        case 0: System.out.println("Thank you!"); return;
                        default: System.out.println("Invalid choice.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                } catch (java.util.NoSuchElementException e) {
                    return;
                }
            }
        }
    }
}
