package com.awt;
import java.awt.*;

public class FirstAwt {
	
	Frame f;
	Button b1;
	Label l_fn;
	Label l_ln;
	Label l_hobby;
	

	TextField tf_fn;
	TextField tf_ln;
	
	Checkbox ch;

	FirstAwt(String s)
	{
		f= new Frame(s);
		l_fn=new Label("First Name:");
		l_fn.setBounds(40, 40, 80, 20);
		f.add(l_fn);
		
		tf_fn=new TextField();
		tf_fn.setBounds(120, 40, 80, 20);
		f.add(tf_fn);
		
		l_ln=new Label("Last Name:");
		l_ln.setBounds(40, 70, 80, 20);
		f.add(l_ln);
		
		tf_ln=new TextField();
		tf_ln.setBounds(120, 70, 80, 20);
		f.add(tf_ln);
		
		l_hobby=new Label("Hobbies:");
		l_hobby.setBounds(40, 100, 80, 20);
		f.add(l_hobby);
		

		ch=new Checkbox("Music");
		ch.setBounds(120, 100, 80, 20);
		f.add(ch);
		
		b1= new Button("Okay");
		b1.setBounds(50, 130, 80, 30);
		f.add(b1);
		
		f.setLayout(null);
		f.setSize(400, 440);
		f.setVisible(true);
	}

	public static void main(String[] args) {
		new FirstAwt("First Frame");
	}


}
