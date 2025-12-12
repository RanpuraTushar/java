package com.exception;

public class CustomException {

	public static void main(String[] args) throws Exception {
		int digit=30, divider = 31, result;
		
		try {
		result= digit/divider;
		if(result==0)
		{
			throw new MyCustomisedException("The result can not be zero");
		}
		System.out.println("Answer is "+result);

		}
		catch(Exception ex)
		{
			System.out.println("error is "+ex.getMessage());

		}
		

	}

}
