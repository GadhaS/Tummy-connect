package frontend;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPage extends JFrame implements ActionListener {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginBtn, registerBtn;

    Color orange = new Color(255, 165, 0);
    Color yellow = new Color(255, 223, 0);

    public LoginPage() {
        setTitle("Tummy Connect - Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 10, 10));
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

        loginBtn = new JButton("Login");
        registerBtn = new JButton("Register");

        loginBtn.setBackground(orange);
        loginBtn.setForeground(Color.WHITE);
        registerBtn.setBackground(orange);
        registerBtn.setForeground(Color.WHITE);

        loginBtn.addActionListener(this);
        registerBtn.addActionListener(this);

        panel.add(loginBtn);
        panel.add(registerBtn);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.equalsIgnoreCase("hotel") && password.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Hotel login successful!");
                dispose();
                new HotelDashboard();
            } else if (username.equalsIgnoreCase("consumer") && password.equals("1234")) {
                JOptionPane.showMessageDialog(this, "Consumer login successful!");
                dispose();
                new ConsumerDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials.");
            }

        } else if (e.getSource() == registerBtn) {
            dispose();
            new RegisterPage();
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
