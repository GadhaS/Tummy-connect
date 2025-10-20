package frontend;

import backend.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegisterPage extends JFrame implements ActionListener {

    JTextField usernameField;
    JPasswordField passwordField;
    JComboBox<String> roleBox;
    JButton registerBtn, backBtn;

    Color orange = new Color(255, 165, 0);
    Color yellow = new Color(255, 223, 0);

    public RegisterPage() {
        setTitle("Tummy Connect - Register");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBackground(yellow);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.DARK_GRAY);
        panel.add(userLabel);

        usernameField = new JTextField();
        panel.add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.DARK_GRAY);
        panel.add(passLabel);

        passwordField = new JPasswordField();
        panel.add(passwordField);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setForeground(Color.DARK_GRAY);
        panel.add(roleLabel);

        roleBox = new JComboBox<>(new String[] { "hotel", "consumer" });
        panel.add(roleBox);

        registerBtn = new JButton("Register");
        backBtn = new JButton("Back");

        registerBtn.setBackground(orange);
        registerBtn.setForeground(Color.WHITE);
        backBtn.setBackground(orange);
        backBtn.setForeground(Color.WHITE);

        registerBtn.addActionListener(this);
        backBtn.addActionListener(this);

        panel.add(registerBtn);
        panel.add(backBtn);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerBtn) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());
            String role = (String) roleBox.getSelectedItem();

            try {
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement("INSERT INTO users (username, password, role) VALUES (?, ?, ?)");
                stmt.setString(1, username);
                stmt.setString(2, password);
                stmt.setString(3, role);

                int rows = stmt.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Registered successfully.");
                    dispose();
                    new LoginPage();
                } else {
                    JOptionPane.showMessageDialog(this, "Registration failed.");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: Username might already exist.");
            }
        } else if (e.getSource() == backBtn) {
            dispose();
            new LoginPage();
        }
    }
}

