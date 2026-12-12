
package com.reservation.forms;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import com.reservation.database.DBConnection;

public class LoginForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color NAVY = new Color(16, 27, 54);
    private final Color PURPLE = new Color(84, 43, 112);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color EMERALD = new Color(8, 126, 131);
    private final Color IVORY = new Color(242, 235, 221);

    public LoginForm() {

        setTitle("Royal Railways | Login");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // LEFT BRANDING PANEL
        JPanel brandingPanel = new JPanel();
        brandingPanel.setLayout(new BoxLayout(brandingPanel, BoxLayout.Y_AXIS));
        brandingPanel.setBackground(NAVY);
        brandingPanel.setBorder(new EmptyBorder(90, 45, 50, 35));

        JLabel logo = new JLabel("✦");
        logo.setFont(new Font("Serif", Font.PLAIN, 65));
        logo.setForeground(GOLD);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("ROYAL RAILWAYS");
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setForeground(IVORY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("PREMIUM RESERVATION SYSTEM");
        subtitle.setFont(new Font("SansSerif", Font.BOLD, 11));
        subtitle.setForeground(GOLD);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "<html><center>Experience a smarter way to travel.<br>" +
            "Book, manage and access your reservations<br>" +
            "through one elegant platform.</center></html>"
        );
        description.setFont(new Font("SansSerif", Font.PLAIN, 15));
        description.setForeground(IVORY);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        brandingPanel.add(Box.createVerticalGlue());
        brandingPanel.add(logo);
        brandingPanel.add(Box.createVerticalStrut(15));
        brandingPanel.add(title);
        brandingPanel.add(Box.createVerticalStrut(8));
        brandingPanel.add(subtitle);
        brandingPanel.add(Box.createVerticalStrut(35));
        brandingPanel.add(description);
        brandingPanel.add(Box.createVerticalGlue());

        // RIGHT LOGIN PANEL
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        loginPanel.setBackground(IVORY);
        loginPanel.setBorder(new EmptyBorder(75, 55, 65, 55));

        JLabel welcome = new JLabel("Welcome Back");
        welcome.setFont(new Font("Serif", Font.BOLD, 32));
        welcome.setForeground(NAVY);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel instruction = new JLabel("Sign in to your account");
        instruction.setFont(new Font("SansSerif", Font.PLAIN, 14));
        instruction.setForeground(new Color(105, 105, 105));
        instruction.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel usernameLabel = new JLabel("USERNAME");
        styleLabel(usernameLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passwordLabel = new JLabel("PASSWORD");
        styleLabel(passwordLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        JButton loginButton = new JButton("SIGN IN  →");
        loginButton.setFont(new Font("SansSerif", Font.BOLD, 15));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(EMERALD);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));

        loginButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(PURPLE);
            }

            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(EMERALD);
            }
        });

        loginButton.addActionListener(e -> login());

        getRootPane().setDefaultButton(loginButton);

        JLabel footer = new JLabel("© 2026 Royal Railways | All Rights Reserved");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 10));
        footer.setForeground(new Color(120, 110, 95));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginPanel.add(welcome);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(instruction);
        loginPanel.add(Box.createVerticalStrut(40));
        loginPanel.add(usernameLabel);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(usernameField);
        loginPanel.add(Box.createVerticalStrut(25));
        loginPanel.add(passwordLabel);
        loginPanel.add(Box.createVerticalStrut(8));
        loginPanel.add(passwordField);
        loginPanel.add(Box.createVerticalStrut(35));
        loginPanel.add(loginButton);
        loginPanel.add(Box.createVerticalGlue());
        loginPanel.add(footer);

        mainPanel.add(brandingPanel);
        mainPanel.add(loginPanel);

        add(mainPanel);
        setVisible(true);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(PURPLE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("SansSerif", Font.PLAIN, 15));
        field.setBackground(Color.WHITE);
        field.setForeground(NAVY);
        field.setCaretColor(EMERALD);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(205, 190, 160), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
    }

    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter username and password.",
                "Missing Details",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Welcome! Login successful.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    dispose();
                    new Dashboard();

                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                this,
                "Database error: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
