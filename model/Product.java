package model;

public class Product extends InventoryItem {
    private String category;

    public Product(String id, String name, String category, double price, int quantity) {
        super(id, name, price, quantity);
        this.category = category;
    }

    @Override
    public String getType() {
        return "General";
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
