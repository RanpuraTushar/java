//que 2
//Write a short Java AWT code example that implements MouseListener example on a frame.
package ass2;

import java.awt.*;
import java.awt.event.*;

public class MouseExample extends Frame implements MouseListener {
    Label l;

    MouseExample() {
        l = new Label("Mouse Event Info Will Appear Here");
        add(l);
        addMouseListener(this);
        setSize(400, 200);
        setLayout(new FlowLayout());
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        l.setText("Mouse Clicked at (" + e.getX() + "," + e.getY() + ")");
    }

    public void mousePressed(MouseEvent e) {
        l.setText("Mouse Pressed");
    }

    public void mouseReleased(MouseEvent e) {
        l.setText("Mouse Released");
    }

    public void mouseEntered(MouseEvent e) {
        l.setText("Mouse Entered Frame");
    }

    public void mouseExited(MouseEvent e) {
        l.setText("Mouse Exited Frame");
    }

    public static void main(String[] args) {
        new MouseExample();
    }
}
