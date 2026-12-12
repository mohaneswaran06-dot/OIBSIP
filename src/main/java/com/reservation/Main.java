
package com.reservation;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.reservation.database.DBConnection;

public class Main {

    public static void main(String[] args) {

        // Apply application theme
        Theme.apply();

        System.out.println("================================");
        System.out.println(" ROYAL RAILWAYS");
        System.out.println(" ONLINE RESERVATION SYSTEM");
        System.out.println("================================");

        // Create database tables
        DBConnection.createTables();

        // Insert default data
        insertDefaultData();

        System.out.println("Database initialization completed!");
        System.out.println("Online Reservation System is ready.");

        // Open Login Screen
        javax.swing.SwingUtilities.invokeLater(() -> {
            new com.reservation.forms.LoginForm();
        });
    }

    private static void insertDefaultData() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            // Default admin account
            String userSQL = """
                    INSERT OR IGNORE INTO users
                    (username, password)
                    VALUES (?, ?)
                    """;

            try (PreparedStatement ps =
                         con.prepareStatement(userSQL)) {

                ps.setString(1, "admin");
                ps.setString(2, "admin123");
                ps.executeUpdate();
            }

            // Sample train details
            String trainSQL = """
                    INSERT OR IGNORE INTO trains
                    (train_number, train_name)
                    VALUES (?, ?)
                    """;

            try (PreparedStatement ps =
                         con.prepareStatement(trainSQL)) {

                ps.setInt(1, 12631);
                ps.setString(2, "Nellai Express");
                ps.executeUpdate();

                ps.setInt(1, 12633);
                ps.setString(2, "Kanyakumari Express");
                ps.executeUpdate();

                ps.setInt(1, 12621);
                ps.setString(2, "Tamil Nadu Express");
                ps.executeUpdate();
            }

            System.out.println("Default admin and trains added!");

        } catch (Exception e) {
            System.out.println("Error inserting default data!");
            e.printStackTrace();
        }
    }
}
