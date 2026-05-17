package hms;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends Thread {  

    JFrame splash;

    SplashScreen() {
        // build the splash window
        splash = new JFrame();
        splash.setUndecorated(true); // no title bar
        splash.setSize(500, 300);
        splash.setLocationRelativeTo(null);
        splash.setLayout(null);
        splash.getContentPane().setBackground(new Color(30, 30, 30));

        JLabel title = new JLabel("Hotel Management System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setBounds(50, 80, 400, 40);
        splash.add(title);

        JLabel sub = new JLabel("Loading, please wait...", SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 14));
        sub.setForeground(Color.LIGHT_GRAY);
        sub.setBounds(50, 130, 400, 30);
        splash.add(sub);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setBounds(100, 200, 300, 20);
        bar.setForeground(new Color(0, 180, 120));
        splash.add(bar);

        splash.setVisible(true);

        // run the thread
        start(); // calls run() below in a separate thread
    }

    @Override
    public void run() {
        // Thread fills the progress bar from 0 to 100
        try {
            for (int i = 0; i <= 100; i++) {
                Thread.sleep(10); // 10ms × 100 = 1 second loading

                // update progress bar safely on Swing thread
                int progress = i;
                SwingUtilities.invokeLater(() -> {
                    JProgressBar bar = (JProgressBar) splash.getContentPane().getComponent(2);
                    bar.setValue(progress);
                });
            }
            
            splash.dispose(); // close splash
            new open();       // open the real login screen

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
} 