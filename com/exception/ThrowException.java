package com.exception;

import java.util.Scanner;

public class ThrowException {

	public static void main(String[] args) throws Exception  {
		System.out.println("Please enter your age");
		Scanner sc=new Scanner(System.in);
		
			int age =sc.nextInt();
			
			if(age<18)
			{
				try {
		throw new Exception("You are minor. It is illegal to dign here");
				}
				catch(Exception ex)
				{

					System.out.println("Please enter your guardian's age");

				}
			}
				else if(age<25) {
					throw new Exception("You are minor. It is illegal to dign here");

				}
				else if(age<25) {
					throw new Exception("You are minor. It is illegal to dign here");

				}else if(age<25) {
					throw new Exception("You are minor. It is illegal to dign here");

				}
				
			}
//		System.out.println("Please enter one digit");
//		Scanner sc=new Scanner(System.in);
//		
//			int divider =sc.nextInt();
//			int digit_one=589;
//			int answer=digit_one/divider;
//			System.out.println("The answer is "+answer);

	}


