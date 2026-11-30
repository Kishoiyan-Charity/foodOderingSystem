// Interface for promotional discounts (Task 5)
interface Discountable {
    void applyDiscount(String promoCode);
}

// FoodItem Class with Encapsulation (Task 3)
class FoodItem {
    private String itemId;
    private String name;
    private double price;
    private boolean isAvailable;

    public FoodItem(String itemId, String name, double price, boolean isAvailable) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public String getItemId() { return itemId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Out of Stock";
        return String.format("[%s] %s - $%.2f (%s)", itemId, name, price, status);
    }
}