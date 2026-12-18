package model;

public class ElectronicProduct extends Product {
    public ElectronicProduct(String id, String name, double price, int quantity) {
        super(id, name, "Electronics", price, quantity);
    }

    @Override
    public String getType() {
        return "Electronic";
    }
}
