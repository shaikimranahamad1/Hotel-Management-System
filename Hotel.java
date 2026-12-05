import java.util.ArrayList;

public class Hotel {
    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1001;
    public Hotel() {
        rooms.add(new StandardRoom(101));
        rooms.add(new StandardRoom(102));
        rooms.add(new StandardRoom(103));
        rooms.add(new DeluxeRoom(201));
        rooms.add(new DeluxeRoom(202));
    }
    public void viewAllRooms() {
        System.out.println("\n--- All Rooms ---");
        for (Room room : rooms) room.displayRoom();
    }
    public void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;
        for (Room room : rooms) {
            if (!room.isBooked()) {
                room.displayRoom();
                found = true;
            }
        }
        if (!found) System.out.println("No rooms available.");
    }
    private Room findRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) return room;
        }
        return null;
    }
    public void bookRoom(String name, String phone, int roomNumber, int days) {
        Room room = findRoom(roomNumber);
        if (room == null) { System.out.println("Room does not exist."); return; }
        if (room.isBooked()) { System.out.println("Room is already booked."); return; }
        if (days <= 0) { System.out.println("Enter a valid number of nights."); return; }
        if (name.trim().isEmpty()) { System.out.println("Customer name cannot be empty."); return; }
        if (!phone.matches("[0-9]{10}")) { System.out.println("Enter a valid 10-digit phone number."); return; }
        Customer customer = new Customer(name.trim(), phone);
        Booking booking = new Booking(nextBookingId++, customer, room, days);
        bookings.add(booking);
        room.setBooked(true);
        System.out.println("\nRoom booked successfully!");
        booking.displayBooking();
    }
    public void viewBookings() {
        if (bookings.isEmpty()) { System.out.println("No active bookings found."); return; }
        System.out.println("\n--- Active Bookings ---");
        for (Booking booking : bookings) booking.displayBooking();
    }
    public void checkout(int bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            if (booking.getBookingId() == bookingId) {
                System.out.println("\n--- Final Bill ---");
                booking.displayBooking();
                booking.getRoom().setBooked(false);
                bookings.remove(i);
                System.out.println("Checkout successful!");
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }
}
