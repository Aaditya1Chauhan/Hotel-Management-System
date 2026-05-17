package hms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;

public class CheckIn {

    CheckIn() {
        JFrame f = new JFrame("Check In");
        f.setBounds(300, 180, 520, 480);
        f.setLayout(null);

        JLabel title = new JLabel("Customer Check In");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(150, 10, 280, 30);
        f.add(title);

        // Customer ID
        JLabel idLabel = new JLabel("Customer ID");
        idLabel.setBounds(50, 60, 120, 30);
        f.add(idLabel);
        JTextField idField = new JTextField();
        idField.setBounds(200, 60, 180, 30);
        f.add(idField);

        // Name
        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 110, 120, 30);
        f.add(nameLabel);
        JTextField nameField = new JTextField();
        nameField.setBounds(200, 110, 180, 30);
        f.add(nameField);

        // Phone
        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(50, 160, 120, 30);
        f.add(phoneLabel);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(200, 160, 180, 30);
        f.add(phoneField);

        // Room No
        JLabel roomLabel = new JLabel("Room No");
        roomLabel.setBounds(50, 210, 120, 30);
        f.add(roomLabel);
        JTextField roomField = new JTextField();
        roomField.setBounds(200, 210, 180, 30);
        f.add(roomField);

        // Check In Date (auto filled)
        JLabel dateLabel = new JLabel("Check In Date");
        dateLabel.setBounds(50, 260, 120, 30);
        f.add(dateLabel);
        JTextField dateField = new JTextField(LocalDate.now().toString());
        dateField.setBounds(200, 260, 180, 30);
        dateField.setEditable(false); // auto filled, not editable
        dateField.setBackground(Color.LIGHT_GRAY);
        f.add(dateField);

        // Room availability status label
        JLabel statusLabel = new JLabel("");
        statusLabel.setBounds(200, 300, 250, 25);
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        f.add(statusLabel);

        // Check room availability when user leaves room field
        roomField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent e) {
                String roomNo = roomField.getText().trim();
                if (roomNo.isEmpty()) return;
                try {
                    conn c = new conn();
                    ResultSet rs = c.s.executeQuery("SELECT availability FROM room WHERE room_no = '" + roomNo + "'");
                    if (rs.next()) {
                        String avail = rs.getString("availability");
                        if (avail.equals("Available")) {
                            statusLabel.setText(" Room is Available");
                            statusLabel.setForeground(new Color(0, 150, 0));
                        } else {
                            statusLabel.setText(" Room is already Occupied");
                            statusLabel.setForeground(Color.RED);
                        }
                    } else {
                        statusLabel.setText(" Room does not exist");
                        statusLabel.setForeground(Color.RED);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Buttons
        JButton checkIn = new JButton("Check In");
        checkIn.setBounds(80, 360, 130, 40);
        checkIn.setBackground(new Color(0, 150, 0));
        checkIn.setForeground(Color.WHITE);
        f.add(checkIn);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(260, 360, 130, 40);
        f.add(cancel);

        cancel.addActionListener(e -> f.dispose());

        checkIn.addActionListener(e -> {
            String id    = idField.getText().trim();
            String name  = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String room  = roomField.getText().trim();
            String date  = dateField.getText();

            // --- VALIDATION ---
            if (id.isEmpty() || name.isEmpty() || phone.isEmpty() || room.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            if (!name.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(null, "Name should only contain letters");
                return;
            }

            if (!phone.matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(null, "Phone must be exactly 10 digits");
                return;
            }

            try {
                conn c = new conn();

                // check if customer ID already exists
                ResultSet rs1 = c.s.executeQuery("SELECT * FROM customer WHERE customer_id = '" + id + "'");
                if (rs1.next()) {
                    JOptionPane.showMessageDialog(null, "Customer ID already exists");
                    return;
                }

                // check room exists and is available
                ResultSet rs2 = c.s.executeQuery("SELECT * FROM room WHERE room_no = '" + room + "'");
                if (!rs2.next()) {
                    JOptionPane.showMessageDialog(null, "Room does not exist");
                    return;
                }
                if (!rs2.getString("availability").e
                		quals("Available")) {
                    JOptionPane.showMessageDialog(null, "Room is already occupied");
                    return;
                }

                // insert customer
                String q1 = "INSERT INTO customer VALUES('" + id + "','" + name + "','" + phone + "','" + room + "','" + date + "','Not Checked Out')";
                c.s.executeUpdate(q1);

                // mark room as occupied
                String q2 = "UPDATE room SET availability = 'Occupied' WHERE room_no = '" + room + "'";
                c.s.executeUpdate(q2);

                // log it
                FileLogger.log("Check In: " + name + " (ID: " + id + ") -> Room " + room);

                JOptionPane.showMessageDialog(null, "Check In Successful!");
                f.dispose();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error during check in");
            }
        });

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}