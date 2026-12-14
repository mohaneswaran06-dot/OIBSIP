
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

public class ViewReservationForm extends JFrame {

    private final Color NAVY = new Color(16, 27, 54);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color PURPLE = new Color(84, 43, 112);
    private final Color EMERALD = new Color(8, 126, 131);
    private final Color IVORY = new Color(242, 235, 221);

    private JTextField pnrField;
    private JTextArea ticketArea;
    private JButton printButton;

    public ViewReservationForm() {

        setTitle("Royal Railways - View Reservation");
        setSize(850, 680);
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
                "YOUR RESERVATION DETAILS",
                SwingConstants.CENTER
        );
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 13));

        header.add(title);
        header.add(subtitle);

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
        searchPanel.setBackground(IVORY);

        JLabel pnrLabel = new JLabel("Enter PNR:");
        pnrLabel.setForeground(NAVY);
        pnrLabel.setFont(new Font("Arial", Font.BOLD, 15));

        pnrField = new JTextField(20);
        pnrField.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton searchButton = createButton("SEARCH", EMERALD);
        JButton clearButton = createButton("CLEAR", PURPLE);

        searchPanel.add(pnrLabel);
        searchPanel.add(pnrField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        // TICKET AREA
        ticketArea = new JTextArea();
        ticketArea.setEditable(false);
        ticketArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        ticketArea.setForeground(NAVY);
        ticketArea.setBackground(Color.WHITE);
        ticketArea.setBorder(new EmptyBorder(20, 25, 20, 25));

        JScrollPane scrollPane = new JScrollPane(ticketArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(GOLD, 2));

        // BUTTON PANEL
        printButton = createButton("PRINT E-TICKET", COPPER);
        printButton.setEnabled(false);

        JPanel bottom = new JPanel();
        bottom.setBackground(IVORY);
        bottom.add(printButton);

        // CORRECT LAYOUT
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(IVORY);
        center.add(searchPanel, BorderLayout.NORTH);
        center.add(scrollPane, BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchReservation());

        clearButton.addActionListener(e -> {
            pnrField.setText("");
            ticketArea.setText("");
            printButton.setEnabled(false);
        });

        printButton.addActionListener(e -> {
            try {
                ticketArea.print();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Printing failed: " + ex.getMessage());
            }
        });

        add(main);
        setVisible(true);
    }

    private final Color COPPER = new Color(184, 92, 56);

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

    private void searchReservation() {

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

            String sql = """
                    SELECT * FROM reservations WHERE pnr = ?
                    """;

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, pnr);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String ticket = """
                                ==============================================
                                         ROYAL RAILWAYS
                                      E-TICKET CONFIRMATION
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
                                    THANK YOU FOR CHOOSING ROYAL RAILWAYS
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

                        ticketArea.setText(ticket);
                        printButton.setEnabled(true);

                    } else {
                        ticketArea.setText("");
                        printButton.setEnabled(false);

                        JOptionPane.showMessageDialog(this,
                                "Reservation Not Found!");
                    }
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }
}
