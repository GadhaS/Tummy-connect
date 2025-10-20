package frontend;

import backend.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class HotelDashboard extends JFrame implements ActionListener {

    JTextField itemNameField, quantityField, priceField;
    JTextArea descriptionArea;
    JButton addBtn;

    Color orange = new Color(255, 165, 0);
    Color yellow = new Color(255, 223, 0);

    public HotelDashboard() {
        setTitle("Tummy Connect - Hotel Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBackground(yellow);

        JLabel nameLabel = new JLabel("Item Name:");
        nameLabel.setForeground(Color.DARK_GRAY);
        panel.add(nameLabel);

        itemNameField = new JTextField();
        panel.add(itemNameField);

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityLabel.setForeground(Color.DARK_GRAY);
        panel.add(quantityLabel);

        quantityField = new JTextField();
        panel.add(quantityField);

        JLabel priceLabel = new JLabel("Price:");
        priceLabel.setForeground(Color.DARK_GRAY);
        panel.add(priceLabel);

        priceField = new JTextField();
        panel.add(priceField);

        JLabel descLabel = new JLabel("Description:");
        descLabel.setForeground(Color.DARK_GRAY);
        panel.add(descLabel);

        descriptionArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(descriptionArea));

        addBtn = new JButton("Add Surplus Food");
        addBtn.setBackground(orange);
        addBtn.setForeground(Color.WHITE);
        addBtn.addActionListener(this);

        panel.add(addBtn);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String itemName = itemNameField.getText();
        String quantity = quantityField.getText();
        String price = priceField.getText();
        String description = descriptionArea.getText();

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO surplus_food (hotel_id, item_name, quantity, price, description) VALUES (?, ?, ?, ?, ?)");
            stmt.setInt(1, 1);
            stmt.setString(2, itemName);
            stmt.setInt(3, Integer.parseInt(quantity));
            stmt.setDouble(4, Double.parseDouble(price));
            stmt.setString(5, description);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Food item added successfully.");
                itemNameField.setText("");
                quantityField.setText("");
                priceField.setText("");
                descriptionArea.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add item.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred.");
        }
    }
}
