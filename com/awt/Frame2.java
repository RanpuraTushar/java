package com.awt;

import java.awt.*;

public class Frame2 {
	
	Frame fr;
	//int a;
	Label lb_fn;
	Label lb_ln;
	Label lb_hobbies;
	Label lb_gender;
	Label lb_language;

	TextField tx_fn;
	TextField tx_ln;
	
    Checkbox ch_music ;
    Checkbox ch_dance ;
    
    CheckboxGroup myRadioGroup;
    
    Checkbox ch_male ;
    Checkbox ch_female ;
    Checkbox ch_other ;
    
    List languageList;
    
	Button bt;
	
	Frame2(String name)
	{
		fr= new Frame(name);
		//a=5;
		
		lb_fn=new Label("First Name");
		lb_fn.setBounds(20, 40, 80, 20);
		fr.add(lb_fn);
		
		tx_fn=new TextField();
		tx_fn.setBounds(100, 40, 80, 20);
		fr.add(tx_fn);
		
		lb_ln=new Label("Last Name");
		lb_ln.setBounds(20,70, 80, 20);
		fr.add(lb_ln);
		
		tx_ln=new TextField();
		tx_ln.setBounds(100, 70, 80, 20);
		fr.add(tx_ln);
		
		lb_hobbies=new Label("Hobbies");
		lb_hobbies.setBounds(20,100, 80, 20);
		fr.add(lb_hobbies);
		
		ch_music = new Checkbox("Music");
		ch_music.setBounds(100, 100, 80, 20);
		fr.add(ch_music);
		
		ch_dance = new Checkbox("Dance");
		ch_dance.setBounds(100, 130, 80, 20);
		fr.add(ch_dance);
		
		 myRadioGroup = new CheckboxGroup();
				 
		lb_gender=new Label("Gender");
		lb_gender.setBounds(20,160, 80, 20);
		fr.add(lb_gender);
	
		ch_male = new Checkbox("Male", myRadioGroup,true);
		ch_male.setBounds(100, 160, 80, 20);
		fr.add(ch_male);
		
		ch_female = new Checkbox("Female", myRadioGroup,false);
		ch_female.setBounds(100, 190, 80, 20);
		fr.add(ch_female);
		
		ch_other = new Checkbox("Other", myRadioGroup,false);
		ch_other.setBounds(100, 220, 80, 20);
		fr.add(ch_other);
		
		lb_language=new Label("Language");
		lb_language.setBounds(20,250, 80, 20);
		fr.add(lb_language);
		
		languageList = new List(10);
		languageList.setBounds(100, 250,150,150);
		fr.add(languageList);
		

		String[] languages
        = { "Java",  "C++", "JavaScript","C", "HTML", "CSS", "Java",  "C++", "JavaScript","C" };
  
		for(int i=0; i<10;i++)
		{
			languageList.add(languages[i]);

		}
		
		bt=new Button("Submit");
		bt.setBounds(60, 450, 50, 20);
		fr.add(bt);
		
		fr.setLayout(null);
		fr.setSize(300,500);
		fr.setVisible(true);
		
	}

	public static void main(String[] args) {
		new Frame2("Information");
	}

}
