package hms;
import javax.swing.*;
import java.awt.*;

public class manageRoom {

    manageRoom() {

        JFrame frame = new JFrame("Manage Rooms");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null); // center
        frame.setResizable(false);

        // image
        ImageIcon mgr = new ImageIcon(ClassLoader.getSystemResource("icon/room.png"));
        Image img = mgr.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel room = new JLabel(scaledIcon);
        room.setBounds(150, 20, 80, 80);

        // button
        JButton addRoom = new JButton("Add Room");
        addRoom.setBounds(120, 120, 150, 35);

        JButton deleteRoom = new JButton("Delete Room");
        deleteRoom.setBounds(120, 170, 150, 35);
// action 
        
        addRoom.addActionListener(e ->{  new AddRoom();});
        deleteRoom.addActionListener(e ->{  new DeleteRoom();});
        
        // add
        frame.add(room);         // add image first
        frame.add(addRoom);
        frame.add(deleteRoom);

        frame.setVisible(true);
    }
}