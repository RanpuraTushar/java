package ass3;




import java.awt.*;
import java.awt.event.*;

public class BorderLayoutDemo extends Frame {

    public BorderLayoutDemo() {
        super("AWT BorderLayout Demo");

        setLayout(new BorderLayout(10, 10));

        add(new Button("North"), BorderLayout.NORTH);
        
        add(new Button("East"), BorderLayout.EAST);
        add(new Button("West"), BorderLayout.WEST);
        add(new Button("South"), BorderLayout.SOUTH);
        add(new Button("Center"), BorderLayout.CENTER);

        setSize(450, 200);

        // Window closing event
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new BorderLayoutDemo();
    }
}

