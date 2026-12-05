public class Booking {
    private final int bookingId;
    private final Customer customer;
    private final Room room;
    private final int days;
    public Booking(int bookingId, Customer customer, Room room, int days) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.days = days;
    }
    public int getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Room getRoom() { return room; }
    public int getDays() { return days; }
    public double getTotalBill() { return room.calculateBill(days); }
    public void displayBooking() {
        System.out.println("----------------------------");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Phone: " + customer.getPhoneNumber());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getRoomType());
        System.out.println("Number of Nights: " + days);
        System.out.printf("Total Bill: Rs. %.2f%n", getTotalBill());
        System.out.println("----------------------------");
    }
}
