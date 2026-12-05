public class DeluxeRoom extends Room {
    private static final double PRICE = 2000;
    public DeluxeRoom(int roomNumber) { super(roomNumber); }
    @Override
    public String getRoomType() { return "Deluxe"; }
    @Override
    public double calculateBill(int days) { return PRICE * days; }
}
