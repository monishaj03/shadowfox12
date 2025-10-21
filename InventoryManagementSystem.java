import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class InventoryManagementSystem extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    private JTextField txtItemName, txtQuantity, txtPrice;

    public InventoryManagementSystem() {
        setTitle("Inventory Management System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Table setup
        String[] columns = {"Item Name", "Quantity", "Price"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        txtItemName = new JTextField();
        txtQuantity = new JTextField();
        txtPrice = new JTextField();

        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(txtItemName);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(txtQuantity);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(txtPrice);

        // Buttons
        JButton btnAdd = new JButton("Add Item");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button actions
        btnAdd.addActionListener(e -> addItem());
        btnDelete.addActionListener(e -> deleteItem());
        btnUpdate.addActionListener(e -> updateItem());
        btnClear.addActionListener(e -> clearFields());

        // Table row selection
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                txtItemName.setText(model.getValueAt(row, 0).toString());
                txtQuantity.setText(model.getValueAt(row, 1).toString());
                txtPrice.setText(model.getValueAt(row, 2).toString());
            }
        });
    }

    private void addItem() {
        String name = txtItemName.getText();
        String qtyStr = txtQuantity.getText();
        String priceStr = txtPrice.getText();

        if (name.isEmpty() || qtyStr.isEmpty() || priceStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return;
        }

        try {
            int qty = Integer.parseInt(qtyStr);
            double price = Double.parseDouble(priceStr);
            model.addRow(new Object[]{name, qty, price});
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity and Price must be numeric");
        }
    }

    private void deleteItem() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            model.removeRow(row);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select an item to delete");
        }
    }

    private void updateItem() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            model.setValueAt(txtItemName.getText(), row, 0);
            model.setValueAt(txtQuantity.getText(), row, 1);
            model.setValueAt(txtPrice.getText(), row, 2);
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Select an item to update");
        }
    }

    private void clearFields() {
        txtItemName.setText("");
        txtQuantity.setText("");
        txtPrice.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InventoryManagementSystem().setVisible(true));
    }
}