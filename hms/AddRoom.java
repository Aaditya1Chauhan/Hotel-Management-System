package hms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddRoom {
    
    AddRoom() {
        JFrame f = new JFrame("Add Room");
        f.setBounds(300, 200, 800, 400);
        f.setLayout(null);
        
        JLabel title = new JLabel("Add Room");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(320, 10, 200, 30);
        f.add(title);

        // Room Number
        JLabel roomNo = new JLabel("Room Number");
        roomNo.setBounds(50, 70, 120, 30);
        f.add(roomNo);

        JTextField troom = new JTextField();
        troom.setBounds(180, 70, 150, 30);
        f.add(troom);

        // Price
        JLabel price = new JLabel("Price");
        price.setBounds(50, 120, 120, 30);
        f.add(price);

        JTextField tprice = new JTextField();
        tprice.setBounds(180, 120, 150, 30);
        f.add(tprice);

        // Bed Type
        JLabel bed = new JLabel("Bed Type");
        bed.setBounds(50, 170, 120, 30);
        f.add(bed);

        String[] bedTypes = {"Single Bed", "Double Bed"};
        JComboBox<String> bedBox = new JComboBox<>(bedTypes);
        bedBox.setBounds(180, 170, 150, 30);
        f.add(bedBox);

        // Room Type (extra useful)
        JLabel type = new JLabel("Room Type");
        type.setBounds(50, 220, 120, 30);
        f.add(type);

        String[] roomTypes = {"Standard", "Deluxe", "Suite"};
        JComboBox<String> typeBox = new JComboBox<>(roomTypes);
        typeBox.setBounds(180, 220, 150, 30);
        f.add(typeBox);

        // Buttons
        JButton add = new JButton("Add Room");
        add.setBounds(60, 280, 120, 40);
        f.add(add);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(200, 280, 120, 40);
        f.add(cancel);

        // Image on right
        ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("icon/addroom.jpg"));
        Image i1 = img.getImage().getScaledInstance(350, 250, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i1));
        image.setBounds(400, 70, 350, 250);
        f.add(image);
        cancel.addActionListener(e -> f.dispose());
        
        
        
        
        // add button action 
        add.addActionListener(e -> {

            String room = troom.getText();
            String rprice = tprice.getText();
            String rbed = (String) bedBox.getSelectedItem();
            String rtype = (String) typeBox.getSelectedItem();

            // Validation
            if(room.equals("") || rprice.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            try {
                conn c = new conn();

                // Check if room already exists
                String checkQuery = "SELECT * FROM room WHERE room_no = '" + room + "'";
                ResultSet rs = c.s.executeQuery(checkQuery);

                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Room already exists");
                } else {
                    // Insert room
                	String query = "INSERT INTO room VALUES('" + room + "','" + rprice + "','" + rbed + "','" + rtype + "','Available')";
                    c.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Room Added Successfully");
                    FileLogger.log("Room Added: Room No " + room);	
                    // Clear fields
                    troom.setText("");
                    tprice.setText("");
                    
                }

            } catch(Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error adding room");
            }
        });
        
        
        
        
        
        
        
        
        
        
        
        
       

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

   
}