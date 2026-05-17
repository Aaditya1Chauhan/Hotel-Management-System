package hms;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddEmployee {

    AddEmployee() {
        JFrame f = new JFrame("Add Employee");
        f.setBounds(300, 200, 500, 500);
        f.setLayout(null);

        JLabel title = new JLabel("Add Employee");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(170, 10, 200, 30);
        f.add(title);

        // Emp ID
        JLabel idLabel = new JLabel("Employee ID");
        idLabel.setBounds(50, 60, 120, 30);
        f.add(idLabel);
        JTextField idField = new JTextField();
        idField.setBounds(180, 60, 150, 30);
        f.add(idField);

        // Name
        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 110, 120, 30);
        f.add(nameLabel);
        JTextField nameField = new JTextField();
        nameField.setBounds(180, 110, 150, 30);
        f.add(nameField);

        // Age
        JLabel ageLabel = new JLabel("Age");
        ageLabel.setBounds(50, 160, 120, 30);
        f.add(ageLabel);
        JTextField ageField = new JTextField();
        ageField.setBounds(180, 160, 150, 30);
        f.add(ageField);

        // Phone
        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(50, 210, 120, 30);
        f.add(phoneLabel);
        JTextField phoneField = new JTextField();
        phoneField.setBounds(180, 210, 150, 30);
        f.add(phoneField);

        // Post
        JLabel postLabel = new JLabel("Post");
        postLabel.setBounds(50, 260, 120, 30);
        f.add(postLabel);
        String[] posts = {"Manager", "Receptionist", "Housekeeping", "Security", "Chef"};
        JComboBox<String> postBox = new JComboBox<>(posts);
        postBox.setBounds(180, 260, 150, 30);
        f.add(postBox);

        // Salary
        JLabel salaryLabel = new JLabel("Salary");
        salaryLabel.setBounds(50, 310, 120, 30);
        f.add(salaryLabel);
        JTextField salaryField = new JTextField();
        salaryField.setBounds(180, 310, 150, 30);
        f.add(salaryField);

        // Buttons
        JButton add = new JButton("Add");
        add.setBounds(60, 355, 100, 35);
        f.add(add);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(200, 355, 100, 35);
        f.add(cancel);

        cancel.addActionListener(e -> f.dispose());

        add.addActionListener(e -> {
            String id     = idField.getText();	
            String name   = nameField.getText();
            String age    = ageField.getText();
            String phone  = phoneField.getText();
            String post   = (String) postBox.getSelectedItem();
            String salary = salaryField.getText();

            // basic validation
            if (id.equals("") || name.equals("") || age.equals("") || salary.equals("")) {
                JOptionPane.showMessageDialog(null, "Please fill all fields");
                return;
            }
// further validation 
            if (!age.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Age must be numeric");
                return;
            }

            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(null, "Phone must be 10 digits");
                return;
            }

            if (!salary.matches("\\d+")) {
                JOptionPane.showMessageDialog(null, "Salary must be numeric");
                return;
            }
            
            
            if (!name.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(null, "Name must contain only letters");
                return;
            }
            
            
            try {
                conn c = new conn();

                // check if employee already exists
                ResultSet rs = c.s.executeQuery("SELECT * FROM employee WHERE emp_id = '" + id + "'");
                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "Employee ID already exists");
                    return;
                }

                // insert
                String query = "INSERT INTO employee VALUES('" + id + "','" + name + "','" + age + "','" + phone + "','" + post + "','" + salary + "')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee Added Successfully!");

                // clear fields
                idField.setText("");
                nameField.setText("");
                ageField.setText("");
                phoneField.setText("");
                salaryField.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error adding employee");
            }
        });
        f.setLocationRelativeTo(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}