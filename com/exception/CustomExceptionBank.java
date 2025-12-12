package com.exception;

public class CustomExceptionBank {

	public static void main(String[] args) {
		
		int openingBalance=50000, withdraw=60000,closingBalance;
		try {
		closingBalance= openingBalance-withdraw;
		if(closingBalance<0 )
		{
			throw new Exception();

		}
		System.out.println("your remaining balance is "+closingBalance);

		}
		catch(Exception ex)
		{
			System.out.println("error is "+ex.getMessage());

		}
	}

}
