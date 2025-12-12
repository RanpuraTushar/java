//que 1
//Write a program that contains three buttons: “Yellow”, “Green” and “Red”. When each button is clicked, change the background colour of the frame accordingly using ActionListener.
package ass2;

import java.awt.*;
import java.awt.event.*;

public class ColorChange extends Frame implements ActionListener {
    Button yellowBtn, greenBtn, redBtn;

    ColorChange() {
        setLayout(new FlowLayout());
        yellowBtn = new Button("Yellow");
        greenBtn = new Button("Green");
        redBtn = new Button("Red");

        add(yellowBtn);
        add(greenBtn);
        add(redBtn);

        yellowBtn.addActionListener(this);
        greenBtn.addActionListener(this);
        redBtn.addActionListener(this);

        setSize(300, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == yellowBtn)
            setBackground(Color.YELLOW);
        else if (e.getSource() == greenBtn)
            setBackground(Color.GREEN);
        else if (e.getSource() == redBtn)
            setBackground(Color.RED);
    }

    public static void main(String[] args) {
        new ColorChange();
    }
}

