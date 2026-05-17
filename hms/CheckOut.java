package hms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CheckOut {

    CheckOut() {
        JFrame f = new JFrame("Check Out");
        f.setBounds(300, 180, 520, 500);
        f.setLayout(null);

        JLabel title = new JLabel("Customer Check Out");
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

        // auto filled fields (read only)
        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 110, 120, 30);
        f.add(nameLabel);
        JTextField nameField = new JTextField();
        nameField.setBounds(200, 110, 180, 30);
        nameField.setEditable(false);
        nameField.setBackground(Color.LIGHT_GRAY);
        f.add(nameField);

        JLabel roomLabel = new JLabel("Room No");
        roomLabel.setBounds(50, 160, 120, 30);
        f.add(roomLabel);
        JTextField roomField = new JTextField();
        roomField.setBounds(200, 160, 180, 30);
        roomField.setEditable(false);
        roomField.setBackground(Color.LIGHT_GRAY);
        f.add(roomField);

        JLabel checkInLabel = new JLabel("Check In Date");
        checkInLabel.setBounds(50, 210, 120, 30);
        f.add(checkInLabel);
        JTextField checkInField = new JTextField();
        checkInField.setBounds(200, 210, 180, 30);
        checkInField.setEditable(false);
        checkInField.setBackground(Color.LIGHT_GRAY);
        f.add(checkInField);

        JLabel checkOutLabel = new JLabel("Check Out Date");
        checkOutLabel.setBounds(50, 260, 120, 30);
        f.add(checkOutLabel);
        JTextField checkOutField = new JTextField(LocalDate.now().toString());
        checkOutField.setBounds(200, 260, 180, 30);
        checkOutField.setEditable(false);
        checkOutField.setBackground(Color.LIGHT_GRAY);
        f.add(checkOutField);

        // Bill display
        JLabel billLabel = new JLabel("Total Bill");
        billLabel.setBounds(50, 310, 120, 30);
        f.add(billLabel);
        JTextField billField = new JTextField();
        billField.setBounds(200, 310, 180, 30);
        billField.setEditable(false);
        billField.setBackground(Color.LIGHT_GRAY);
        billField.setFont(new Font("Arial", Font.BOLD, 14));
        f.add(billField);

        // Search button — fetches customer details by ID
        JButton search = new JButton("Search");
        search.setBounds(200, 60, 80, 30); // sits next to ID field
        search.setBounds(390, 60, 90, 30);
        f.add(search);

        search.addActionListener(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter Customer ID");
                return;
            }

            try {
                conn c = new conn();

                // fetch customer
                ResultSet rs = c.s.executeQuery("SELECT * FROM customer WHERE customer_id = '" + id + "'");

                if (!rs.next()) {
                    JOptionPane.showMessageDialog(null, "Customer not found");
                    return;
                }

                String checkOutStatus = rs.getString("check_out");
                if (!checkOutStatus.equals("Not Checked Out")) {
                    JOptionPane.showMessageDialog(null, "Customer has already checked out");
                    return;
                }

                String name      = rs.getString("name");
                String room      = rs.getString("room_no");
                String checkIn   = rs.getString("check_in");

                nameField.setText(name);
                roomField.setText(room);
                checkInField.setText(checkIn);

                // calculate bill
                LocalDate inDate  = LocalDate.parse(checkIn);
                LocalDate outDate = LocalDate.now();
                long days = ChronoUnit.DAYS.between(inDate, outDate);
                if (days == 0) days = 1; // minimum 1 day charge

                // fetch room price
                ResultSet rs2 = c.s.executeQuery("SELECT price FROM room WHERE room_no = '" + room + "'");
                if (rs2.next()) {
                    int price = Integer.parseInt(rs2.getString("price"));
                    long bill = days * price;
                    billField.setText("Rs. " + bill + "  (" + days + " day(s) x Rs." + price + ")");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error fetching customer");
            }
        });

        // Buttons
        JButton checkOut = new JButton("Check Out");
        checkOut.setBounds(80, 400, 130, 40);
        checkOut.setBackground(new Color(180, 0, 0));
        checkOut.setForeground(Color.WHITE);
        f.add(checkOut);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(260, 400, 130, 40);
        f.add(cancel);

        cancel.addActionListener(e -> f.dispose());

        checkOut.addActionListener(e -> {
            String id   = idField.getText().trim();
            String room = roomField.getText().trim();

            if (id.isEmpty() || room.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please search for a customer first");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(null,
                    "Confirm check out for " + nameField.getText() + "?\nTotal: " + billField.getText(),
                    "Confirm Check Out",
                    JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) return;

            try {
                conn c = new conn();

                // update check out date in customer table
                String q1 = "UPDATE customer SET check_out = '" + LocalDate.now() + "' WHERE customer_id = '" + id + "'";
                c.s.executeUpdate(q1);

                // mark room as available again
                String q2 = "UPDATE room SET availability = 'Available' WHERE room_no = '" + room + "'";
                c.s.executeUpdate(q2);

                // log it
                FileLogger.log("Check Out: " + nameField.getText() + " (ID: " + id + ") <- Room " + room + " | Bill: " + billField.getText());

                JOptionPane.showMessageDialog(null, "Check Out Successful!\nBill: " + billField.getText());
                f.dispose();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error during check out");
            }
        });

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}