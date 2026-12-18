package service;

import model.Product;

import java.util.ArrayList;

public class InventoryManager {
    private final ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (findProduct(product.getId()) != null)
            throw new IllegalArgumentException("Product ID already exists.");
        products.add(product);
    }

    public ArrayList<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public Product findProduct(String id) {
        for (Product product : products) {
            if (product.getId().equalsIgnoreCase(id)) return product;
        }
        return null;
    }

    public void updateProduct(String id, String name, String category, double price, int quantity) {
        Product product = findProduct(id);
        if (product == null) throw new IllegalArgumentException("Product not found.");
        product.setName(name);
        product.setCategory(category);
        product.setPrice(price);
        product.setQuantity(quantity);
    }

    public void deleteProduct(String id) {
        Product product = findProduct(id);
        if (product == null) throw new IllegalArgumentException("Product not found.");
        products.remove(product);
    }

    public void changeStock(String id, int amount, boolean stockIn) {
        Product product = findProduct(id);
        if (product == null) throw new IllegalArgumentException("Product not found.");
        if (amount <= 0) throw new IllegalArgumentException("Quantity must be greater than zero.");
        if (!stockIn && product.getQuantity() < amount)
            throw new IllegalArgumentException("Not enough stock.");
        product.setQuantity(product.getQuantity() + (stockIn ? amount : -amount));
    }
}
