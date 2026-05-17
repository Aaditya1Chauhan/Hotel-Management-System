package hms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteRoom {

    DeleteRoom() {
        JFrame f = new JFrame("Delete Room");
        f.setBounds(500, 300, 400, 220);
        f.setLayout(null);

        // Title
        JLabel title = new JLabel("Delete Room");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(130, 10, 200, 30);
        f.add(title);

        // Room Number
        JLabel roomNo = new JLabel("Room No:");
        roomNo.setBounds(40, 70, 100, 30);
        f.add(roomNo);

        JTextField troom = new JTextField();
        troom.setBounds(130, 70, 180, 30);
        f.add(troom);

        // Delete Button
        JButton delete = new JButton("Delete");
        delete.setBounds(60, 130, 100, 30);
        f.add(delete);

        // Cancel Button
        JButton cancel = new JButton("Cancel");
        cancel.setBounds(200, 130, 100, 30);
        f.add(cancel);

        // Close on cancel
        cancel.addActionListener(e -> f.dispose());
        
        
        // delete room action
        delete.addActionListener(e -> {

            String roomn = troom.getText();

            if(roomn.equals("")) {
                JOptionPane.showMessageDialog(null, "Enter Room Number");
                return;
            }

            try {
                conn c = new conn();

                // Check if room exists
                String checkQuery = "SELECT * FROM room WHERE room_no = '" + roomn + "'";
                ResultSet rs = c.s.executeQuery(checkQuery);

                if(rs.next()) {

                    // Confirmation popup
                    int confirm = JOptionPane.showConfirmDialog(
                            null,
                            "Delete Room " + roomn + "?",
                            "Confirm",
                            JOptionPane.YES_NO_OPTION
                    );

                    if(confirm == JOptionPane.YES_OPTION) {

                        String query = "DELETE FROM room WHERE room_no = '" + roomn + "'";
                        c.s.executeUpdate(query);

                        JOptionPane.showMessageDialog(null, "Room Deleted Successfully");
                        FileLogger.log("Room Deleted: Room No " + roomn);
                        troom.setText("");
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Room does not exist");
                }

            } catch(Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error deleting room");
            }
        });
        
        
        
    

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    
}