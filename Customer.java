public class Customer {
    private final String name;
    private final String phoneNumber;
    public Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
}
