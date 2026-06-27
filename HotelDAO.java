package com.hospitality;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HotelDAO {
    public boolean addHotel(String name, String location, String amenities) {
        String query = "INSERT INTO Hotels (name, location, amenities) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, location);
            pstmt.setString(3, amenities);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void retrieveAndPrintHotels() {
        String query = "SELECT * FROM Hotels";
        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            System.out.println("\n--- HOTEL DATABASE LOG ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("hotel_id") +
                        " | Name: " + rs.getString("name") +
                        " | Location: " + rs.getString("location") +
                        " | Amenities: " + rs.getString("amenities"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}