package frontend;

import backend.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ConsumerDashboard extends JFrame {

    JTextArea foodListArea;

    Color orange = new Color(255, 165, 0);
    Color yellow = new Color(255, 223, 0);

    public ConsumerDashboard() {
        setTitle("Tummy Connect - Consumer Dashboard");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(yellow);

        JLabel title = new JLabel("Available Surplus Food", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(Color.DARK_GRAY);
        panel.add(title, BorderLayout.NORTH);

        foodListArea = new JTextArea();
        foodListArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(foodListArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
        setVisible(true);

        loadSurplusFood();
    }

    private void loadSurplusFood() {
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT item_name, quantity, price, description FROM surplus_food");
            ResultSet rs = stmt.executeQuery();

            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("Item: ").append(rs.getString("item_name")).append("\n");
                sb.append("Quantity: ").append(rs.getInt("quantity")).append("\n");
                sb.append("Price: ₹").append(rs.getDouble("price")).append("\n");
                sb.append("Description: ").append(rs.getString("description")).append("\n");
                sb.append("-------------------------------------------------\n");
            }

            foodListArea.setText(sb.toString());

        } catch (Exception e) {
            e.printStackTrace();
            foodListArea.setText("Failed to load data.");
        }
    }
}
