package hms;
import java.awt.Color;	
import java.sql.*; 
import java.awt.Font;

import javax.swing.*;

public class open {
	open(){
		
		JFrame front = new JFrame(); // opening image frame
		front.setSize(1366, 800);
		front.setLayout(null);
		
		ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon1.jpg"));
		JLabel icon1 = new JLabel(i1);
		icon1.setBounds(0, 0, 1530, 1000  );
		front.add(icon1);  
		front.setVisible(true);
	//	front.setExtendedState(JFrame.MAXIMIZED_BOTH);
	//	front.setUndecorated(true); // removes title bar & borders
		
		// adding login page
		
		
		JLabel username = new JLabel("Username");
		JLabel password = new JLabel("Password");

		username.setBounds(300, 300, 100, 100);
		password.setBounds(300, 375, 100, 100);
		// color 
		username.setForeground(Color.white);
		password.setForeground(Color.white);
		
		// font 
		
		username.setFont(new Font("Mango Grotesque", Font.PLAIN, 60));
		password.setFont(new Font("Mango Grotesque", Font.PLAIN, 60));
		icon1.add(username);
		icon1.add(password);
		
		//field login and password
		
		JTextField userfield = new JTextField();
		JPasswordField passfield = new JPasswordField();
		userfield.setBounds(420, 330, 150, 30);
		passfield.setBounds(420, 405, 150, 30);
		
		icon1.add(userfield);
		icon1.add(passfield);
		
		
		
		// adding button (login)
		
		JButton login = new JButton("Login");
		login.setFont(new Font("Aerial", Font.BOLD, 15 ));
		 login.addActionListener(e ->{
			 String usr = userfield.getText();
			 String pass = new String(passfield.getPassword());
			 try {
			        conn c = new conn();

			        String query = "SELECT * FROM login WHERE username = '" + usr + "' AND password = '" + pass + "'";
			        
			        ResultSet rs = c.s.executeQuery(query);

			        if (rs.next()) {
			            front.setVisible(false);

			            // build loading screen
			            JFrame loading = new JFrame();
			            loading.setUndecorated(true);
			            loading.setSize(400, 220);
			            loading.setLocationRelativeTo(null);
			            loading.setLayout(null);
			            loading.getContentPane().setBackground(new Color(30, 30, 30));

			            JLabel msg = new JLabel("Welcome, " + usr + "!", SwingConstants.CENTER);
			            msg.setFont(new Font("Arial", Font.BOLD, 20));
			            msg.setForeground(Color.WHITE);
			            msg.setBounds(50, 50, 300, 35);
			            loading.add(msg);

			            JLabel sub = new JLabel("Loading dashboard...", SwingConstants.CENTER);
			            sub.setFont(new Font("Arial", Font.PLAIN, 13));
			            sub.setForeground(Color.LIGHT_GRAY);
			            sub.setBounds(50, 90, 300, 25);
			            loading.add(sub);

			            JProgressBar bar = new JProgressBar(0, 100);
			            bar.setBounds(60, 140, 280, 18);
			            bar.setForeground(new Color(0, 180, 120));
			            loading.add(bar);

			            loading.setVisible(true);

			            // start thread using Runnable 
			            LoginLoader loader = new LoginLoader(loading, bar, usr);
			            Thread t = new Thread(loader);
			            t.start();
			        }
			  else {
				    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
				}

			    } catch(Exception ex) {
			    	JOptionPane.showMessageDialog(null, "Database Error!"); 
			        
			    }
			 
			 
			 
		 });
	login.setBounds(300, 480, 270, 25);	
	icon1.add(login);
	
	
	// register button 
	JButton register = new JButton("Register");

	register.setOpaque(false);
	register.setContentAreaFilled(false);
	register.setBorderPainted(false);
	register.setFocusPainted(false);
	register.setFont(new Font("Calibri", Font.PLAIN, 14));
	register.setBounds(400, 510, 270, 25);
    register.setForeground(Color.WHITE);
    
    register.addMouseListener(new mousehover(register)); // register hover
    
    
    
	icon1.add(register);
	
	
	
	
	icon1.revalidate(); // idk hovering issue fix
	icon1.repaint();    // same
	
	}
	public static void main(String[] args) {
		
		new SplashScreen(); // threading starts here

		//new open();
	}

}
