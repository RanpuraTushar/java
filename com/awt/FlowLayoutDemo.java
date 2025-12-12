//que_4

package com.awt;

import java.awt.*;
import java.awt.event.*;

public class FlowLayoutDemo extends Frame {

    public FlowLayoutDemo() {
        super("AWT FlowLayout Demo");

        // Correct FlowLayout usage
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        add(new Button("Button 1"));
        add(new Button("Button 2"));
        add(new Button("Button 3"));
        add(new Button("Button 4"));
        add(new Button("Button 5"));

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
