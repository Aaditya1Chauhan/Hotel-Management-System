package hms;
import javax.swing.*;
import java.awt.*;

public class ManageEmployee {

    ManageEmployee() {
        JFrame frame = new JFrame("Manage Employees");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

  // adding icon 
        ImageIcon mge = new ImageIcon(ClassLoader.getSystemResource("icon/employee.png"));
        Image img = mge.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(img);

        JLabel emp = new JLabel(scaledIcon);
        emp.setBounds(150, 20, 80, 80);  
        frame.add(emp);
        
        
        
        
        
        
        // buttons
        JButton addEmp = new JButton("Add Employee");
        addEmp.setBounds(120, 100, 150, 35);
        frame.add(addEmp);

        JButton deleteEmp = new JButton("Delete Employee");
        deleteEmp.setBounds(120, 155, 150, 35);
        frame.add(deleteEmp);

      addEmp.addActionListener(e -> { new AddEmployee(); });
        deleteEmp.addActionListener(e -> { new DeleteEmployee(); });

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}