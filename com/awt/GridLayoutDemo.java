package com.awt;

import java.awt.*;
import java.awt.event.*;

public class GridLayoutDemo extends Frame {
	public GridLayoutDemo() {
		super("awt gridlayout Demo");
		setLayout(new GridLayout(5,3,10,10));
		
		for(int i=1;i<=10;i++) {
			add (new Button ("btn" + i));
		}
		setSize(300,300);
		addWindowListener(new WindowAdapter() {
			public void WindowClosing(WindowEvent we) {
				dispose();
				System.exit(0);
				
			}
		});
		setVisible(true);
	}

	public static void main(String[] args) {
		new GridLayoutDemo();

	}

}
