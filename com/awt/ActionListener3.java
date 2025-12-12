package com.awt;

import java.awt.*;
import java.awt.event.*;

public class ActionListener3 implements ActionListener{

	Checkbox cb1, cb2, cb3;
	Frame f;
	  Label lb, lb_show;
	 ActionListener3(){
	      
	      f = new Frame("CheckBox");
	        lb = new Label("Food Menu");
	      lb_show = new Label();

	        lb.setBounds(150, 50, 300, 20);
	        lb_show.setBounds(50, 300, 300, 20);


	        cb1 = new Checkbox("Pizza @ 500");
	        cb1.setBounds(100, 100, 150, 20);
	        cb2 = new Checkbox("Pasta @ 200");
	        cb2.setBounds(100, 150, 150, 20);
	        cb3 = new Checkbox("Garlic Bread @ 200");
	        cb3.setBounds(100, 200, 150, 20);

	        Button b = new Button("Order");
	        b.setBounds(100, 250, 80, 30);
	      
	        b.addActionListener(this);

	        f.add(lb);
	        f.add(lb_show);

	        f.add(cb1);
	        f.add(cb2);
	        f.add(cb3);
	        f.add(b);

	        f.setSize(400, 400);
	        f.setLayout(null);
	        f.setVisible(true);
	    }

	    public void actionPerformed(ActionEvent e){
	      
	        float amount = 0;
	        String msg = "";
	        if (cb1.getState()) {
	            amount += 500;
	            msg = "Pizza: 500\n";
	        }
	        if (cb2.getState()) {
	            amount += 200;
	            msg += "Pasta: 200\n";
	        }
	        if (cb3.getState()) {
	            amount += 200;
	            msg += "Garlic Bread: 200\n";
	        }
	        lb_show.setText(msg);
	        
	        
	    }

	    public static void main(String[] args) { 
	      new ActionListener3(); 
	    }

		
}
