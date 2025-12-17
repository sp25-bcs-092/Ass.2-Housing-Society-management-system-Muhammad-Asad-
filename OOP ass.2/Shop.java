public class Shop {
    private String id;
    private double price = 3_000_000;
    private boolean available = true;

    public Shop(String id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getId() {
        return id;
    }
}
