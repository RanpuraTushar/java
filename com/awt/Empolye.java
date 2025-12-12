package com.awt;

public class Empolye {
	int id;
	String name;
	float salary;
	double netsalary;
	
	Empolye(int i , String n ,int n1 , float s){
		id = i;
		name = n;
		salary = s;
	
		netsalary = n1;
		
	}
	
	void calculatesalary(){
		double hra,da = 8000;
		if(salary > 50000) {
		    hra = salary * 0.20;
		}
		else {
			hra = salary*0.10;
		}
		
		netsalary = salary + hra + da;
	}
	
	void display() {
		System.out.println("Your id is: " + id);
		System.out.println("Your name is: " + name);
		System.out.println("Your salary is: " + salary);
		System.out.println("Your netsalary is: " + netsalary);
		
	}
	 

	public static void main(String[] args) {
		Empolye e1 = new Empolye(101, "Tushar", 30000,50000);
		e1.display();

	}

}