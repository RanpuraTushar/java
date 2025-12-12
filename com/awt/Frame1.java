package com.awt;
import java.awt.*;

public class Frame1 extends Frame {
	
	Frame1(String name, int h, int w)
	{
		super(name);
		setSize(h,w);
		setVisible(true);
	}
	
	
	public static void main(String[] args) {
		new Frame1("First frame",700,700);
	}

}
