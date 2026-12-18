package gui;

import model.Product;
import model.ElectronicProduct;
import model.GroceryProduct;
import service.InventoryManager;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class InventoryGUI extends JFrame {
    private final InventoryManager manager = new InventoryManager();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Category", "Type", "Price", "Quantity"}, 0) {
        public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    public InventoryGUI() {
        setTitle("Inventory Management System");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Inventory Management System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(18, 5, 10, 5));
        add(title, BorderLayout.NORTH);

        table.setRowHeight(26);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout());
        addButton(buttons, "Add Product", this::addProduct);
        addButton(buttons, "Update", this::updateProduct);
        addButton(buttons, "Delete", this::deleteProduct);
        addButton(buttons, "Stock In", () -> changeStock(true));
        addButton(buttons, "Stock Out", () -> changeStock(false));
        addButton(buttons, "Refresh", this::refresh);
        add(buttons, BorderLayout.SOUTH);

        manager.addProduct(new ElectronicProduct("E101", "Keyboard", 850, 12));
        manager.addProduct(new GroceryProduct("G101", "Rice 5kg", 420, 20));
        refresh();
    }

    private void addButton(JPanel panel, String text, Runnable action) {
        JButton button = new JButton(text);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    private void addProduct() {
        JTextField id = new JTextField();
        JTextField name = new JTextField();
        String[] categories = {"General", "Electronics", "Grocery"};
        JComboBox<String> category = new JComboBox<>(categories);
        JTextField price = new JTextField();
        JTextField quantity = new JTextField();
        Object[] fields = {"Product ID", id, "Product Name", name, "Category", category,
                "Price", price, "Quantity", quantity};
        if (JOptionPane.showConfirmDialog(this, fields, "Add Product",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            String c = category.getSelectedItem().toString();
            double p = Double.parseDouble(price.getText());
            int q = Integer.parseInt(quantity.getText());
            if (id.getText().isBlank() || name.getText().isBlank() || p < 0 || q < 0)
                throw new IllegalArgumentException("Enter valid product information.");
            Product product;
            if (c.equals("Electronics"))
                product = new ElectronicProduct(id.getText().trim(), name.getText().trim(), p, q);
            else if (c.equals("Grocery"))
                product = new GroceryProduct(id.getText().trim(), name.getText().trim(), p, q);
            else
                product = new Product(id.getText().trim(), name.getText().trim(), c, p, q);
            manager.addProduct(product);
            refresh();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Product selectedProduct() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a product.");
            return null;
        }
        return manager.findProduct(tableModel.getValueAt(row, 0).toString());
    }

    private void updateProduct() {
        Product product = selectedProduct();
        if (product == null) return;
        JTextField name = new JTextField(product.getName());
        JTextField category = new JTextField(product.getCategory());
        JTextField price = new JTextField(String.valueOf(product.getPrice()));
        JTextField quantity = new JTextField(String.valueOf(product.getQuantity()));
        Object[] fields = {"Name", name, "Category", category, "Price", price, "Quantity", quantity};
        if (JOptionPane.showConfirmDialog(this, fields, "Update Product",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            double p = Double.parseDouble(price.getText());
            int q = Integer.parseInt(quantity.getText());
            if (name.getText().isBlank() || p < 0 || q < 0)
                throw new IllegalArgumentException("Enter valid information.");
            manager.updateProduct(product.getId(), name.getText().trim(),
                    category.getText().trim(), p, q);
            refresh();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteProduct() {
        Product product = selectedProduct();
        if (product == null) return;
        if (JOptionPane.showConfirmDialog(this, "Delete " + product.getName() + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            manager.deleteProduct(product.getId());
            refresh();
        }
    }

    private void changeStock(boolean stockIn) {
        Product product = selectedProduct();
        if (product == null) return;
        String input = JOptionPane.showInputDialog(this, "Enter quantity:");
        if (input == null) return;
        try {
            manager.changeStock(product.getId(), Integer.parseInt(input), stockIn);
            refresh();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refresh() {
        tableModel.setRowCount(0);
        for (Product p : manager.getProducts()) {
            tableModel.addRow(new Object[]{p.getId(), p.getName(), p.getCategory(),
                    p.getType(), p.getPrice(), p.getQuantity()});
        }
    }
}
