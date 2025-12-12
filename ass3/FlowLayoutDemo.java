//que_3

package ass3;

import java.awt.*;
import java.awt.event.*;

public class FlowLayoutDemo extends Frame {

    public FlowLayoutDemo() {
        super("AWT FlowLayout Demo");

        // Correct FlowLayout usage
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        add(new Button("one"));
        add(new Button("two"));
        add(new Button("three"));
        add(new Button("four"));
        

        setSize(400, 150);

        // Window Closing event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new FlowLayoutDemo();
    }
}
