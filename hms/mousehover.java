package hms;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class mousehover extends MouseAdapter {

    private JButton register;

    public mousehover(JButton register) {
        this.register = register;
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        register.setForeground(Color.CYAN);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        register.setForeground(Color.WHITE);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        new RegistePage(); // open new page
    }
}