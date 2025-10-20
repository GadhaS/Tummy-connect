package frontend;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame implements ActionListener {

    Color orange = new Color(255, 165, 0);
    Color yellow = new Color(255, 223, 0);

    JButton loginBtn, registerBtn, foodBtn, hotelDetailsBtn, profileBtn;

    public HomePage() {
        setTitle("TUMMY CONNECT - Home");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(yellow);

        JLabel titleLabel = new JLabel("TUMMY CONNECT", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(orange);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel navbar = new JPanel();
        navbar.setBackground(orange);
        navbar.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));

        loginBtn = new JButton("Login");
        registerBtn = new JButton("Register");
        foodBtn = new JButton("Food");
        hotelDetailsBtn = new JButton("Hotel Details");
        profileBtn = new JButton("My Profile");

        JButton[] buttons = {loginBtn, registerBtn, foodBtn, hotelDetailsBtn, profileBtn};
        for (JButton btn : buttons) {
            btn.setBackground(yellow);
            btn.setForeground(orange);
            btn.setFocusPainted(false);
            btn.addActionListener(this);
            navbar.add(btn);
        }

        mainPanel.add(navbar, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn) {
            dispose();
            new LoginPage();
        } else if (e.getSource() == registerBtn) {
            dispose();
            new RegisterPage();
        } else if (e.getSource() == foodBtn) {
            JOptionPane.showMessageDialog(this, "Food section coming soon!");
        } else if (e.getSource() == hotelDetailsBtn) {
            JOptionPane.showMessageDialog(this, "Hotel details coming soon!");
        } else if (e.getSource() == profileBtn) {
            JOptionPane.showMessageDialog(this, "My Profile coming soon!");
        }
    }

    public static void main(String[] args) {
        new HomePage();
    }
}
