package hms;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Info {

    Info() {
        JFrame f = new JFrame("Information");
        f.setBounds(400, 250, 420, 300);
        f.setLayout(null);

        JLabel title = new JLabel("Information Center");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(100, 20, 250, 30);
        f.add(title);

        JButton roomBtn = new JButton("Room Info");
        roomBtn.setBounds(120, 80, 160, 40);
        f.add(roomBtn);

        JButton empBtn = new JButton("Employee Info");
        empBtn.setBounds(120, 140, 160, 40);
        f.add(empBtn);

        JButton custBtn = new JButton("Customer Info");
        custBtn.setBounds(120, 200, 160, 40);
        f.add(custBtn);

        roomBtn.addActionListener(e -> showRoomInfo());
        empBtn.addActionListener(e -> showEmployeeInfo());
        custBtn.addActionListener(e -> showCustomerInfo());

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    void showRoomInfo() {
        JFrame f = new JFrame("Room Info");
        f.setBounds(200, 150, 750, 400);
        f.setLayout(null);

        String[] columns = {"Room No", "Price", "Bed Type", "Room Type", "Availability"};
        String[][] data = getRoomData();

        JTable table = new JTable(data, columns);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 700, 320);
        f.add(sp);

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    void showEmployeeInfo() {
        JFrame f = new JFrame("Employee Info");
        f.setBounds(200, 150, 750, 400);
        f.setLayout(null);

        String[] columns = {"Emp ID", "Name", "Age", "Phone", "Post", "Salary"};
        String[][] data = getEmployeeData();

        JTable table = new JTable(data, columns);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 700, 320);
        f.add(sp);

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    void showCustomerInfo() {
        JFrame f = new JFrame("Customer Info");
        f.setBounds(200, 150, 750, 400);
        f.setLayout(null);

        String[] columns = {"Customer ID", "Name", "Phone", "Room No", "Check In", "Check Out"};
        String[][] data = getCustomerData();

        JTable table = new JTable(data, columns);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 700, 320);
        f.add(sp);

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    String[][] getRoomData() {
        try {
            conn c = new conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM room");
            int count = 0;
            while (rs.next()) count++;

            String[][] data = new String[count][5];
            rs = c.s.executeQuery("SELECT * FROM room");
            int i = 0;
            while (rs.next()) {
                data[i][0] = rs.getString("room_no");
                data[i][1] = rs.getString("price");
                data[i][2] = rs.getString("bed_type");
                data[i][3] = rs.getString("room_type");
                data[i][4] = rs.getString("availability");
                i++;
            }
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return new String[0][0];
        }
    }

    String[][] getEmployeeData() {
        try {
            conn c = new conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM employee");
            int count = 0;
            while (rs.next()) count++;

            String[][] data = new String[count][6];
            rs = c.s.executeQuery("SELECT * FROM employee");
            int i = 0;
            while (rs.next()) {
                data[i][0] = rs.getString("emp_id");
                data[i][1] = rs.getString("name");
                data[i][2] = rs.getString("age");
                data[i][3] = rs.getString("phone");
                data[i][4] = rs.getString("post");
                data[i][5] = rs.getString("salary");
                i++;
            }
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return new String[0][0];
        }
    }

    String[][] getCustomerData() {
        try {
            conn c = new conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM customer");
            int count = 0;
            while (rs.next()) count++;

            String[][] data = new String[count][6];
            rs = c.s.executeQuery("SELECT * FROM customer");
            int i = 0;
            while (rs.next()) {
                data[i][0] = rs.getString("customer_id");
                data[i][1] = rs.getString("name");
                data[i][2] = rs.getString("phone");
                data[i][3] = rs.getString("room_no");
                data[i][4] = rs.getString("check_in");
                data[i][5] = rs.getString("check_out");
                i++;
            }
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return new String[0][0];
        }
    }
}