package hms;
import java.sql.*;
public class conn {
	

	Connection c;
    Statement s;

    public conn() {
        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect database
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hms",
                "root",
                "Aaditya@1312"   // pass
            );

            s = c.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}