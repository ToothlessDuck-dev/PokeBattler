
package org.example.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseTest {

    public static void main(String[] args) {

        String sql = "SELECT * FROM element WHERE name = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "FIRE");

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    System.out.println(
                            "Element: " + result.getString("name")
                    );
                }
            }

            System.out.println("Successfully connected to PostgreSQL!");

        } catch (SQLException e) {
            System.out.println("Database connection failed:");
            e.printStackTrace();
        }
    }
}
