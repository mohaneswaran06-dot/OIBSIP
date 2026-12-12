
package com.reservation.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class Dashboard extends JFrame {

    private final Color NAVY = new Color(16, 27, 54);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color PURPLE = new Color(84, 43, 112);
    private final Color EMERALD = new Color(8, 126, 131);
    private final Color IVORY = new Color(242, 235, 221);
    private final Color COPPER = new Color(184, 92, 56);

    public Dashboard() {

        setTitle("Royal Railways - Dashboard");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(IVORY);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel title = new JLabel("ROYAL RAILWAYS");
        title.setForeground(GOLD);
        title.setFont(new Font("Serif", Font.BOLD, 30));

        JLabel subtitle = new JLabel("PREMIUM RESERVATION SYSTEM");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel heading = new JPanel(new GridLayout(2, 1));
        heading.setBackground(NAVY);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        JLabel welcome = new JLabel("WELCOME ADMIN");
        welcome.setForeground(GOLD);
        welcome.setFont(new Font("Arial", Font.BOLD, 15));
        header.add(welcome, BorderLayout.EAST);

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 8, 12));
        sidebar.setBackground(PURPLE);
        sidebar.setBorder(new EmptyBorder(25, 15, 25, 15));
        sidebar.setPreferredSize(new Dimension(230, 0));

        JButton dashboardBtn = createButton("DASHBOARD", GOLD);
        JButton bookBtn = createButton("BOOK TICKET", EMERALD);
        JButton cancelBtn = createButton("CANCEL TICKET", COPPER);
        JButton viewBtn = createButton("VIEW RESERVATION", NAVY);
        JButton logoutBtn = createButton("LOGOUT", new Color(150, 45, 55));

        sidebar.add(dashboardBtn);
        sidebar.add(bookBtn);
        sidebar.add(cancelBtn);
        sidebar.add(viewBtn);
        sidebar.add(new JLabel());
        sidebar.add(logoutBtn);

        // CONTENT
        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setBackground(IVORY);
        content.setBorder(new EmptyBorder(35, 35, 35, 35));

        JLabel welcomeTitle = new JLabel("Welcome to Royal Railways");
        welcomeTitle.setForeground(NAVY);
        welcomeTitle.setFont(new Font("Serif", Font.BOLD, 28));

        JLabel description = new JLabel(
                "Manage your railway reservations with comfort and elegance."
        );
        description.setForeground(PURPLE);
        description.setFont(new Font("Arial", Font.PLAIN, 15));

        JPanel intro = new JPanel(new GridLayout(2, 1, 5, 5));
        intro.setBackground(IVORY);
        intro.add(welcomeTitle);
        intro.add(description);

        JPanel cards = new JPanel(new GridLayout(2, 2, 22, 22));
        cards.setBackground(IVORY);

        cards.add(createCard("01", "BOOK TICKET",
                "Reserve your railway journey.", EMERALD));

        cards.add(createCard("02", "VIEW RESERVATION",
                "Find your ticket using PNR.", PURPLE));

        cards.add(createCard("03", "CANCEL TICKET",
                "Cancel an existing reservation.", COPPER));

        cards.add(createCard("04", "PREMIUM SERVICE",
                "Simple and elegant reservation management.", NAVY));

        content.add(intro, BorderLayout.NORTH);
        content.add(cards, BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);
        main.add(sidebar, BorderLayout.WEST);
        main.add(content, BorderLayout.CENTER);

        // BUTTON ACTIONS
        dashboardBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "You are already on Dashboard."));

        bookBtn.addActionListener(e -> new ReservationForm());

        cancelBtn.addActionListener(e -> new CancellationForm());

        viewBtn.addActionListener(e -> new ViewReservationForm());

        logoutBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginForm();
            }
        });

        add(main);
        setVisible(true);
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setBorder(new EmptyBorder(15, 10, 15, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(GOLD);
                button.setForeground(NAVY);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
                button.setForeground(Color.WHITE);
            }
        });

        return button;
    }

    private JPanel createCard(
            String number,
            String title,
            String description,
            Color color
    ) {

        JPanel card = new JPanel(new BorderLayout(10, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel numberLabel = new JLabel(number);
        numberLabel.setForeground(GOLD);
        numberLabel.setFont(new Font("Serif", Font.BOLD, 30));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(color);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 17));

        JLabel descriptionLabel = new JLabel(
                "<html>" + description + "</html>"
        );
        descriptionLabel.setForeground(NAVY);
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        textPanel.setBackground(Color.WHITE);
        textPanel.add(titleLabel);
        textPanel.add(descriptionLabel);

        card.add(numberLabel, BorderLayout.NORTH);
        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }
}
