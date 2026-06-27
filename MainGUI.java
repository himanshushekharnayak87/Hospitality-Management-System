package com.hospitality;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainGUI extends JFrame {

    public MainGUI() {
        setTitle("Hotel Reservation System");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Grid Layout matching the assignment structure
        setLayout(new GridLayout(5, 1, 3, 3));

        JButton btnAddHotel = new JButton("Add Hotel");
        JButton btnAddRoom = new JButton("Add Room");
        JButton btnAddGuest = new JButton("Add Guest");
        JButton btnAddReservation = new JButton("Add Reservation");
        JButton btnRetrieveData = new JButton("Retrieve Data");

        // Action listener to handle the Add Hotel database submission logic
        btnAddHotel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = JOptionPane.showInputDialog("Enter Hotel Name:");
                String location = JOptionPane.showInputDialog("Enter Hotel Location:");
                String amenities = JOptionPane.showInputDialog("Enter Hotel Amenities:");

                if (name != null && !name.trim().isEmpty()) {
                    HotelDAO dao = new HotelDAO();
                    if(dao.addHotel(name, location, amenities)) {
                        JOptionPane.showMessageDialog(null, "Hotel Added Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Error writing to database.");
                    }
                }
            }
        });

        // Placeholders for other button dialog prompts requested in the guidelines
        btnAddRoom.addActionListener(e -> JOptionPane.showInputDialog("Enter Room Details:"));
        btnAddGuest.addActionListener(e -> JOptionPane.showInputDialog("Enter Guest Details:"));
        btnAddReservation.addActionListener(e -> JOptionPane.showInputDialog("Enter Check-in Date:"));

        // Trigger retrieving hotel rows and logging to system output console stream
        btnRetrieveData.addActionListener(e -> {
            HotelDAO dao = new HotelDAO();
            dao.retrieveAndPrintHotels();
            JOptionPane.showMessageDialog(null, "Data printed to your IntelliJ console log window successfully!");
        });

        add(btnAddHotel);
        add(btnAddRoom);
        add(btnAddGuest);
        add(btnAddReservation);
        add(btnRetrieveData);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}