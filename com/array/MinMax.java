package com.array;
import java.util.Arrays;
import java.util.Collections;


public class MinMax {
	public static void main(String[] args) {
		int arr[]={5,13,31,49,-45,57,2,18,6, 1};
		String movies[]= {"lmno","ABCD","EFGH","xyz"};
		Arrays.sort(movies);
		System.out.println(Arrays.toString(movies));
		Arrays.sort(arr);
		Arrays.sort(movies, Collections.reverseOrder());
		System.out.println(Arrays.toString(movies));

//		for(int i=0; i<=arr.length-1;i++)
//		{
//			System.out.println(arr[i]);
//		}
		System.out.println(Arrays.toString(arr));
		System.out.println("Minimum number is " +arr[0]);
		System.out.println("Maximum number is " +arr[arr.length-1]);


//		for(int i=0; i<=arr.length-1;i++)
//			{
//			System.out.println(arr[i]);
//
//			}
		String[] cars = {"Volvo", "BMW", "Tesla","Audi"};
		String[] cars2 = {"Volvo", "BMW",  "Maruti"};

		System.out.println(Arrays.compare(cars, cars2)); 
		System.out.println(Arrays.equals(cars, cars2)); 
		String[] fruits = {"Banana", "Orange", "Apple", "Mango"};
		Arrays.fill(fruits,3,4,"Kiwi");
	      System.out.println(Arrays.toString(fruits));


		
//		int min=arr[0];
		
//		for(int i=0; i<=arr.length-1;i++)
//		{
//			if(min>arr[i]) 
//			{
//				min=arr[i];
//			}
//		}
//		System.out.println("min number is " + min);

//		int max=arr[0];

//		for(int i=0; i<=arr.length-1;i++)
//		{
//		if(max<arr[i])
//		{
//			max=arr[i];
//		}
//
//		}
//		System.out.println("Max number is "+ max);

	}

}
