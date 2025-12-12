package com.awt;

import java.awt.*;
import java.awt.event.*;

public class ActionListener2 {
	
     public static void main(String[] args){
		
    	 Frame f = new Frame("ActionListener");
    		Button b = new Button("Click Me");
    	    Label lb = new Label();
    	    
	     f.setSize(500, 300);
	     f.setLayout(null);
	     f.setVisible(true);
	     f.setBackground(Color.red);

	     
	     b.setBounds(180, 120, 80, 40);
	     f.add(b);
	     b.setBackground(Color.gray);
	     TextField tf = new TextField();
	     tf.setBounds(50, 50, 300, 30);
	     f.add(tf);

	     lb.setBounds(100, 150, 300, 30);
	     f.add(lb);

	     b.addActionListener((new ActionListener() {
	       	         public void actionPerformed(ActionEvent e){
	             
	             lb.setText("Hello " + tf.getText() + ", "
	                        + "Welcome to JG University");
	       	         }}));}}
