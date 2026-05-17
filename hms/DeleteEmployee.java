package hms;
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteEmployee {

    DeleteEmployee() {
        JFrame f = new JFrame("Delete Employee");
        f.setBounds(500, 300, 400, 220);
        f.setLayout(null);

        JLabel title = new JLabel("Delete Employee");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(110, 10, 220, 30);
        f.add(title);

        JLabel idLabel = new JLabel("Employee ID:");
        idLabel.setBounds(40, 70, 110, 30);
        f.add(idLabel);

        JTextField idField = new JTextField();
        idField.setBounds(150, 70, 180, 30);
        f.add(idField);

        JButton delete = new JButton("Delete");
        delete.setBounds(60, 130, 100, 35);
        f.add(delete);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(200, 130, 100, 35);
        f.add(cancel);

        cancel.addActionListener(e -> f.dispose());

        delete.addActionListener(e -> {
            String id = idField.getText();

            if (id.equals("")) {
                JOptionPane.showMessageDialog(null, "Enter Employee ID");
                return;
            }

            try {
                conn c = new conn();

                ResultSet rs = c.s.executeQuery("SELECT * FROM employee WHERE emp_id = '" + id + "'");

                if (rs.next()) {
                    int confirm = JOptionPane.showConfirmDialog(null,
                            "Delete employee " + rs.getString("name") + "?",
                            "Confirm", JOptionPane.YES_NO_OPTION);

                    if (confirm == JOptionPane.YES_OPTION) {
                        c.s.executeUpdate("DELETE FROM employee WHERE emp_id = '" + id + "'");
                        JOptionPane.showMessageDialog(null, "Employee Deleted Successfully!");
                        idField.setText("");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Employee ID not found");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error deleting employee");
            }
        });

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}