
package com.reservation.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.reservation.database.DBConnection;

public class CancellationForm extends JFrame {

    private final Color NAVY = new Color(16, 27, 54);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color PURPLE = new Color(84, 43, 112);
    private final Color EMERALD = new Color(8, 126, 131);
    private final Color IVORY = new Color(242, 235, 221);
    private final Color COPPER = new Color(184, 92, 56);

    private JTextField pnrField;
    private JTextArea detailsArea;
    private JButton cancelButton;

    public CancellationForm() {

        setTitle("Royal Railways - Cancel Ticket");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(IVORY);
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(18, 10, 18, 10));

        JLabel title = new JLabel("ROYAL RAILWAYS", SwingConstants.CENTER);
        title.setForeground(GOLD);
        title.setFont(new Font("Serif", Font.BOLD, 29));

        JLabel subtitle = new JLabel(
                "TICKET CANCELLATION",
                SwingConstants.CENTER
        );
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 13));

        header.add(title);
        header.add(subtitle);

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 18));
        searchPanel.setBackground(IVORY);

        JLabel pnrLabel = new JLabel("Enter PNR:");
        pnrLabel.setForeground(NAVY);
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 15));

        pnrField = new JTextField(20);
        pnrField.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton searchButton = createButton("SEARCH BOOKING", EMERALD);
        JButton clearButton = createButton("CLEAR", PURPLE);

        searchPanel.add(pnrLabel);
        searchPanel.add(pnrField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        // DETAILS AREA
        detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        detailsArea.setForeground(NAVY);
        detailsArea.setBackground(Color.WHITE);
        detailsArea.setBorder(new EmptyBorder(20, 25, 20, 25));

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(GOLD, 2));

        // BOTTOM BUTTONS
        cancelButton = createButton("CONFIRM CANCELLATION", COPPER);
        cancelButton.setEnabled(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(IVORY);
        bottom.add(cancelButton);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(IVORY);
        center.add(searchPanel, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchBooking());

        clearButton.addActionListener(e -> clearForm());

        cancelButton.addActionListener(e -> cancelBooking());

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
        button.setBorder(new EmptyBorder(12, 20, 12, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(GOLD);
                    button.setForeground(NAVY);
                }
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(color);
                    button.setForeground(Color.WHITE);
                }
            }
        });

        return button;
    }

    private void searchBooking() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter PNR!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            String sql = "SELECT * FROM reservations WHERE pnr = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String details = """
                                ==============================================
                                         ROYAL RAILWAYS
                                      BOOKING DETAILS
                                ==============================================

                                  PNR NUMBER       : %s

                                  PASSENGER NAME   : %s

                                  TRAIN NUMBER     : %s

                                  TRAIN NAME       : %s

                                  TRAVEL CLASS     : %s

                                  JOURNEY DATE     : %s

                                  SOURCE STATION   : %s

                                  DESTINATION      : %s

                                ==============================================
                                """.formatted(
                                rs.getString("pnr"),
                                rs.getString("passenger_name"),
                                rs.getString("train_number"),
                                rs.getString("train_name"),
                                rs.getString("class_type"),
                                rs.getString("journey_date"),
                                rs.getString("source_station"),
                                rs.getString("destination_station")
                        );

                        detailsArea.setText(details);
                        cancelButton.setEnabled(true);

                    } else {

                        detailsArea.setText("");
                        cancelButton.setEnabled(false);

                        JOptionPane.showMessageDialog(this,
                                "Reservation Not Found!");
                    }
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Search failed: " + e.getMessage());
        }
    }

    private void cancelBooking() {

        String pnr = pnrField.getText().trim();

        if (pnr.isEmpty()) {
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to cancel this ticket?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this,
                        "Database connection failed!");
                return;
            }

            String sql = "DELETE FROM reservations WHERE pnr = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "TICKET CANCELLED SUCCESSFULLY!",
                            "Royal Railways",
                            JOptionPane.INFORMATION_MESSAGE);

                    clearForm();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Reservation not found!");
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Cancellation failed: " + e.getMessage());
        }
    }

    private void clearForm() {

        pnrField.setText("");
        detailsArea.setText("");
        cancelButton.setEnabled(false);
    }
}
