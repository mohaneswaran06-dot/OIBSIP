
package com.reservation.forms;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.UUID;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import com.reservation.database.DBConnection;

public class ReservationForm extends JFrame {

    private final Color NAVY = new Color(16, 27, 54);
    private final Color GOLD = new Color(212, 175, 55);
    private final Color PURPLE = new Color(84, 43, 112);
    private final Color EMERALD = new Color(8, 126, 131);
    private final Color IVORY = new Color(242, 235, 221);
    private final Color COPPER = new Color(184, 92, 56);

    private JTextField passengerField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JTextField dateField;
    private JTextField sourceField;
    private JTextField destinationField;
    private JComboBox<String> classBox;

    public ReservationForm() {

        setTitle("Royal Railways - Book Ticket");
        setSize(850, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(IVORY);
        main.setBorder(new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(18, 15, 18, 15));

        JLabel title = new JLabel("ROYAL RAILWAYS", SwingConstants.CENTER);
        title.setForeground(GOLD);
        title.setFont(new Font("Serif", Font.BOLD, 30));

        JLabel subtitle = new JLabel(
                "PREMIUM TICKET RESERVATION",
                SwingConstants.CENTER
        );
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Arial", Font.BOLD, 13));

        header.add(title);
        header.add(subtitle);

        // FORM
        JPanel form = new JPanel(new GridLayout(8, 2, 15, 16));
        form.setBackground(IVORY);
        form.setBorder(new EmptyBorder(25, 20, 25, 20));

        passengerField = new JTextField();
        trainNumberField = new JTextField();
        trainNameField = new JTextField();
        trainNameField.setEditable(false);
        dateField = new JTextField();
        sourceField = new JTextField();
        destinationField = new JTextField();

        classBox = new JComboBox<>(new String[]{
                "Sleeper",
                "AC 3 Tier",
                "AC 2 Tier",
                "AC First Class"
        });

        addField(form, "Passenger Name", passengerField);
        addField(form, "Train Number", trainNumberField);
        addField(form, "Train Name", trainNameField);
        addField(form, "Travel Class", classBox);
        addField(form, "Journey Date (YYYY-MM-DD)", dateField);
        addField(form, "Source Station", sourceField);
        addField(form, "Destination Station", destinationField);

        // BUTTONS
        JButton fetchButton = createButton("FETCH TRAIN", EMERALD);
        JButton bookButton = createButton("BOOK TICKET", PURPLE);
        JButton clearButton = createButton("CLEAR FORM", COPPER);

        fetchButton.addActionListener(e -> fetchTrain());
        bookButton.addActionListener(e -> bookTicket());
        clearButton.addActionListener(e -> clearForm());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 12));
        buttons.setBackground(IVORY);
        buttons.add(fetchButton);
        buttons.add(bookButton);
        buttons.add(clearButton);

        main.add(header, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    private void addField(
            JPanel panel,
            String label,
            JComponent field
    ) {
        JLabel text = new JLabel(label);
        text.setForeground(NAVY);
        text.setFont(new Font("Arial", Font.BOLD, 14));

        field.setFont(new Font("Arial", Font.PLAIN, 14));

        if (field instanceof JTextField) {
            field.setPreferredSize(new Dimension(250, 35));
        }

        panel.add(text);
        panel.add(field);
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
        button.setBorder(new EmptyBorder(12, 22, 12, 22));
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

    private void fetchTrain() {

        String number = trainNumberField.getText().trim();

        if (number.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Train Number!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection failed!");
                return;
            }

            String sql = "SELECT train_name FROM trains WHERE train_number = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, Integer.parseInt(number));

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        trainNameField.setText(rs.getString("train_name"));
                    } else {
                        trainNameField.setText("");
                        JOptionPane.showMessageDialog(this, "Train Not Found!");
                    }
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Train number must contain digits only!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching train: " + e.getMessage());
        }
    }

    private void bookTicket() {

        String passenger = passengerField.getText().trim();
        String trainNumber = trainNumberField.getText().trim();
        String trainName = trainNameField.getText().trim();
        String classType = (String) classBox.getSelectedItem();
        String journeyDate = dateField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destinationField.getText().trim();

        if (passenger.isEmpty() || trainNumber.isEmpty()
                || trainName.isEmpty() || journeyDate.isEmpty()
                || source.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        if (source.equalsIgnoreCase(destination)) {
            JOptionPane.showMessageDialog(this,
                    "Source and destination cannot be the same!");
            return;
        }

        try {
            LocalDate date = LocalDate.parse(journeyDate);

            if (date.isBefore(LocalDate.now())) {
                JOptionPane.showMessageDialog(this,
                        "Journey date cannot be in the past!");
                return;
            }

            int number = Integer.parseInt(trainNumber);

            if (number <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid train number!");
                return;
            }

            String pnr = UUID.randomUUID()
                    .toString()
                    .replace("-", "")
                    .substring(0, 10)
                    .toUpperCase();

            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {
                    JOptionPane.showMessageDialog(this, "Database connection failed!");
                    return;
                }

                String sql = """
                        INSERT INTO reservations
                        (pnr, passenger_name, train_number, train_name,
                         class_type, journey_date, source_station,
                         destination_station)
                        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                        """;

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setString(1, pnr);
                    ps.setString(2, passenger);
                    ps.setInt(3, number);
                    ps.setString(4, trainName);
                    ps.setString(5, classType);
                    ps.setString(6, journeyDate);
                    ps.setString(7, source);
                    ps.setString(8, destination);

                    ps.executeUpdate();
                }
            }

            JOptionPane.showMessageDialog(this,
                    "TICKET BOOKED SUCCESSFULLY!\n\nPNR: " + pnr,
                    "Royal Railways",
                    JOptionPane.INFORMATION_MESSAGE);

            clearForm();

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter date in YYYY-MM-DD format!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid numeric train number!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Booking failed: " + e.getMessage());
        }
    }

    private void clearForm() {

        passengerField.setText("");
        trainNumberField.setText("");
        trainNameField.setText("");
        dateField.setText("");
        sourceField.setText("");
        destinationField.setText("");
        classBox.setSelectedIndex(0);
    }
}
