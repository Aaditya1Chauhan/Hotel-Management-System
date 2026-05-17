package hms;

import javax.swing.*;
import java.awt.*;

public class LoginLoader implements Runnable {

    private JProgressBar bar;
    private JFrame loading;
    private String username;

    public LoginLoader(JFrame loading, JProgressBar bar, String username) {
        this.loading  = loading;
        this.bar      = bar;
        this.username = username;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i <= 100; i++) {
                Thread.sleep(15);
                int progress = i;
                SwingUtilities.invokeLater(() -> bar.setValue(progress));
            }
            loading.dispose();
            SwingUtilities.invokeLater(() -> new dashboard());

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}