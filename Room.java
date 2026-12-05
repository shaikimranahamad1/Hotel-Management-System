public abstract class Room {
    private final int roomNumber;
    private boolean booked;
    public Room(int roomNumber) { this.roomNumber = roomNumber; }
    public int getRoomNumber() { return roomNumber; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
    public abstract String getRoomType();
    public abstract double calculateBill(int days);
    public void displayRoom() {
        System.out.printf("%d | %s | Rs. %.2f per night | %s%n", roomNumber, getRoomType(), calculateBill(1), booked ? "Booked" : "Available");
    }
}
