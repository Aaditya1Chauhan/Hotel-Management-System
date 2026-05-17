package hms;
import javax.swing.*;

import java.awt.*;

public class dashboard {
	JFrame dash;
	dashboard(){
		
		
		// creating frame and adding image
		 dash = new JFrame();
		dash.setLayout(null);
		dash.setBounds(0, 0, 1550, 820);
		ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("icon/icon2.png"));
		ImageIcon upes = new ImageIcon(ClassLoader.getSystemResource("icon/upes.png"));
		JLabel icon2 = new JLabel(i2);
		icon2.setBounds(0, 0, 1550, 820);
		Image upesscale = upes.getImage().getScaledInstance(300, 150, Image.SCALE_SMOOTH);
		ImageIcon scaledIcon1 = new ImageIcon(upesscale);

		
		JLabel upesicon = new JLabel(scaledIcon1);
		upesicon.setBounds(1100, 300, 300, 150);
		
		dash.setVisible(true);
		dash.add(icon2);
	//	icon2.add(upesicon);
		
		
		
		// CREATING room  BUTTON
		
		
		ImageIcon rm = new ImageIcon(ClassLoader.getSystemResource("icon/room.png")); 
		Image img = rm.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH); // scaling icon
		ImageIcon scaledIcon2 = new ImageIcon(img);
		JButton rooms = new JButton("Manage Rooms", scaledIcon2);
		rooms.setBounds(100, 100, 200, 50);
		
		icon2.add(rooms);
		
		rooms.addActionListener(e->{new manageRoom();});
		
		// creating checkin button 
		
		ImageIcon ci = new ImageIcon(ClassLoader.getSystemResource("icon/check-in.png")); 
		Image im2 = ci.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH); // scaling icon
		ImageIcon scaledIcon3 = new ImageIcon(im2);
		JButton checki = new JButton("Check IN", scaledIcon3);
		checki.setBounds(100, 200, 200, 50);
		
		icon2.add(checki);
		// checkin action
		checki.addActionListener(e -> { new CheckIn(); });
		
		
		// creating checkout button 
		ImageIcon co = new ImageIcon(ClassLoader.getSystemResource("icon/checkout.png")); 
		Image img3 = co.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH); // scaling icon
		ImageIcon scaledIcon4 = new ImageIcon(img3);
		JButton checko = new JButton("Check Out", scaledIcon4);
		checko.setBounds(100, 300, 200, 50);
		
		icon2.add(checko);
		
		//checkout action
		checko.addActionListener(e -> { new CheckOut(); });
		
		
		// managing employee button 
		
		
		
		ImageIcon emp = new ImageIcon(ClassLoader.getSystemResource("icon/teamwork.png")); 
		Image img4 = emp.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH); // scaling icon
		ImageIcon scaledIcon5 = new ImageIcon(img4);
		JButton manageemp = new JButton("Manage Employees", scaledIcon5);
		manageemp.setBounds(100, 400, 200, 50);
		manageemp.addActionListener(e -> { new ManageEmployee(); });
		icon2.add(manageemp);
		
		
// info icon
		
		ImageIcon inf = new ImageIcon(ClassLoader.getSystemResource("icon/info.png")); 
		Image img5 = inf.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH); // scaling icon
		ImageIcon scaledIcon6 = new ImageIcon(img5);
		JButton iconi = new JButton("Info", scaledIcon6);
		iconi.setBounds(100, 500, 200, 50);
		
		icon2.add(iconi);
		
		
		// info action
		iconi.addActionListener(e -> { new Info(); });
		
		// logout icon 
		
		ImageIcon lgt = new ImageIcon(ClassLoader.getSystemResource("icon/switch.png")); 
		Image img6 = lgt.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH); // scaling icon
		ImageIcon scaledIcon7 = new ImageIcon(img6);
		JButton logt = new JButton("Logout", scaledIcon7);
		logt.setBounds(100, 600, 200, 50);
		logt.setBackground(Color.RED);
		icon2.add(logt) ;
		icon2.revalidate(); // idk hovering issue fix
		icon2.repaint(); 
		
		logt.addActionListener(e -> {new logout(dash);});
	}
	


}
