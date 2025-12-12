//que_10
//Write a Java AWT program that contains following details.
//Last Name (textField), First Name (textField), Food Choice [Veg, Non-veg,
//Jain] (can choose one option only), cuisine [Indian, Chinese, Mexican, Italian]
//(can choose multiple options) and button.
package ass2;

import java.awt.*;
import java.awt.event.*;

public class FoodForm extends Frame implements ActionListener {
    TextField firstName, lastName;
    Checkbox veg, nonveg, jain;
    Checkbox indian, chinese, mexican, italian;
    Button submit;

    FoodForm() {
        setLayout(new FlowLayout());

        add(new Label("Last Name:"));
        lastName = new TextField(10);
        add(lastName);

        add(new Label("First Name:"));
        firstName = new TextField(10);
        add(firstName);

        add(new Label("Food Choice:"));
        CheckboxGroup foodGroup = new CheckboxGroup();
        veg = new Checkbox("Veg", foodGroup, false);
        nonveg = new Checkbox("Non-Veg", foodGroup, false);
        jain = new Checkbox("Jain", foodGroup, false);
        add(veg); add(nonveg); add(jain);

        add(new Label("Cuisine:"));
        indian = new Checkbox("Indian");
        chinese = new Checkbox("Chinese");
        mexican = new Checkbox("Mexican");
        italian = new Checkbox("Italian");
        add(indian); add(chinese); add(mexican); add(italian);

        submit = new Button("Submit");
        add(submit);
        submit.addActionListener(this);

        setSize(400, 300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        System.out.println("Form Submitted Successfully!");
    }

    public static void main(String[] args) {
        new FoodForm();
    }
}
