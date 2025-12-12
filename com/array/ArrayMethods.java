package com.array;

import java.util.Arrays;
import java.util.Collections;

public class ArrayMethods {

	public static void main(String[] args) {
		String[] cars = {"Honda", "BMW", "Tesla","Audi"};
//		Arrays.fill(cars, "Hyundai");
		Arrays.fill(cars, 1,3,"Hyundai");

		System.out.println(Arrays.toString(cars)); 

		
//		String[] cars = {"Honda", "BMW", "Tesla","Audi"};
//		String[] cars2 = {"Honda", "BMW", "Tesla","Audi"};
//
//		System.out.println(Arrays.compare(cars, cars2)); 
//		System.out.println(Arrays.equals(cars, cars2)); 
		//
		
		//
		//
//		int arr[]={5,13,31,49,-45,57,2,18,6, 1};
//		String movies[]= {"lmno","ABCD","EFGH","xyz"};
//		Arrays.sort(movies);
//		System.out.println(Arrays.toString(movies));
//		Arrays.sort(arr);
//		Arrays.sort(movies, Collections.reverseOrder());
//		System.out.println(Arrays.toString(movies));
	}

}
