package model;

public class GroceryProduct extends Product {
    public GroceryProduct(String id, String name, double price, int quantity) {
        super(id, name, "Grocery", price, quantity);
    }

    @Override
    public String getType() {
        return "Grocery";
    }
}
