public class StandardRoom extends Room {
    private static final double PRICE = 1000;
    public StandardRoom(int roomNumber) { super(roomNumber); }
    @Override
    public String getRoomType() { return "Standard"; }
    @Override
    public double calculateBill(int days) { return PRICE * days; }
}
