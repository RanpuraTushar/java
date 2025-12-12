package com.abstractExample;

import java.util.Scanner;


public class AbstractDemo {

	public static void main(String[] args) {
		
System.out.println("Enter your name");
Scanner sc=new Scanner(System.in);
String name=sc.nextLine();
System.out.println("Your name is "+name);

		int i,j,k,l,n=1;
		for(i=1; i<=5;i++) { //row 
			
			for(j=5; j>=i;j--) //space
			{
				System.out.print(" ");
			}
			for(k=1; k<=i;k++)// ascending digits 
			{
				System.out.print(k);
			}
			for(l=i-1;l>=1;l--)
			{
				System.out.print(l);

			}
//			if(i>1)
//			{
//				for(l=n; l>=1;l--)
//				{
//					System.out.print(l);
//				}
//				n++;
//			}
			System.out.println();

	}
		
	}
}
//1
//121
//12321
//		Car a1=new Audi();
//		//a1 is a reference variable of Car and object of Audi
//		Car b1=new Bmw();
//		//b1 is a reference variable of Car and object of Bmw
//
//		objectOf(b1);
//	}
//	
//		public static void objectOf(Car c1)
//		// Car's variable c1 as a argument/parameter
//		{
//		}

