package com.array;

public class Array2 {

	public static void main(String[] args) {
		int arr1[]={10,20,30,40};
		//for(initialisation;condition;inc/dec)
		System.out.print("The digits are ");
		int sum=0;
		for(int i=0;i<arr1.length;i++)
		{
			System.out.print(arr1[i]+" ");
			sum=sum+arr1[i];
		}
		System.out.println();

		System.out.println("The sum of the digits are "+sum);
        int multiArray[][] = { { 1, 2, 3 }, { 4, 5 } };
        System.out.println(multiArray[0][1]); 



}

}
