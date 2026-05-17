package hms;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
public class RegistePage {
	
	RegistePage() {
        JFrame frame = new JFrame("Register");
        frame.setBounds(500, 250, 400, 300);
        frame.setLayout(null);

        // Title
        JLabel title = new JLabel("Register");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(140, 10, 200, 30);
        frame.add(title);

        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 70, 100, 30);
        frame.add(userLabel);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(150, 70, 180, 30);
        frame.add(usernameField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 120, 100, 30);
        frame.add(passLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 120, 180, 30);
        frame.add(passwordField);

        // Register Button
        JButton register = new JButton("Register");
        register.setBounds(60, 190, 120, 35);
        frame.add(register);

        // Cancel Button
        JButton cancel = new JButton("Cancel");
        cancel.setBounds(200, 190, 120, 35);
        frame.add(cancel);

        // Cancel action
        cancel.addActionListener(e -> frame.dispose());

        // Register logic
        register.addActionListener(e -> {

            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());

            if(user.equals("") || pass.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }

            try {
                conn c = new conn();

                String query = "INSERT INTO login VALUES('" + user + "','" + pass + "')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Registered Successfully");

                frame.dispose();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: Username may already exist");
            }
        });

        frame.setVisible(true);
       
	
}}
