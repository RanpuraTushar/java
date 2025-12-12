package com.awt;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class AwtEvents implements ActionListener   {
	Frame fr;
	Label lb_fn;
	Label lb_show;

	TextField tx_fn;
	Button bt;
	
	AwtEvents(String name)
	{
		fr= new Frame(name);
		
		lb_fn=new Label("First Name");
		lb_fn.setBounds(20, 40, 80, 20);
		fr.add(lb_fn);
		
		tx_fn=new TextField();
		tx_fn.setBounds(100, 40, 80, 20);
		fr.add(tx_fn);
		
		
		bt=new Button("Submit");
		bt.setBounds(60, 100, 50, 20);
		bt.addActionListener(this);
		fr.add(bt);
		
		lb_show=new Label();
		lb_show.setBounds(20, 130, 80, 20);
		fr.add(lb_show);
		
		fr.setLayout(null);
		fr.setSize(300,300);
		fr.setVisible(true);
		
	}
	public static void main(String[] args) {
		new AwtEvents("Events ");

	}
	@Override
	public void actionPerformed(ActionEvent e) {
		String name=tx_fn.getText();
//		System.out.print(name);
		lb_show.setText(name);
	}
	
	

}
