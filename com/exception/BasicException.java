package com.exception;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BasicException {

	public static void main(String[] args) {
		int age=0;
		System.out.println("Please enter your age");
		Scanner sc=new Scanner(System.in);
		
		try {
			age =sc.nextInt();
			System.out.println("Your age is "+age);

		}
		catch(InputMismatchException in)
		{
			System.out.println("Please eneter your age in numbes");
		}
		catch(Exception ex)
		{
			System.out.println(ex.toString());

		}
		finally {
			System.out.println("from finally");
		}
		
		
		
		

//		int marks[]= {90,92,98,97};
//
//		try {
//		System.out.println(marks[5]);
//		}
//		catch(ArrayIndexOutOfBoundsException ex)
//		{
//			System.out.println(ex.toString());
//		}
//		finally {
//			System.out.println(marks[marks.length-1]);
//		}
		
		
	}

}
