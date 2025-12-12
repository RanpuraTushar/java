package com.exception;

import java.util.Scanner;

public class codeException {

	public static void main(String[] args) throws Exception {
		int number;
		Scanner sc=new Scanner(System.in);

		System.out.println("Please enter emergency helpline number:");
		number=sc.nextInt();
		
		try {
			if(number == 100 ||number==108 ||number ==1095)
		{
			
			throw new Exception(""+number);
			
		}
		else {
			throw new Exception("0");

		}
		}
		catch(Exception ex)
		{
//			System.out.println(ex.toString().contains("100"));

			if(ex.toString().contains("100") )
			{
				System.out.println("Police is on the way..");
			}
			else {
				System.out.println(ex.toString());

			}
			
		}

	}

}
