package com.array;

public class MultiArray2 {

	public static void main(String[] args) {
		int[][] marks= { {10,20}, {45,50}};
		
		for(int i=0; i<2;i++)
		 {
			 for(int j=0;j<2;j++)
			 {
				 System.out.println("value of marks["+i+"]["+j+"] " 
						 +marks[i][j]);			 }
		 }

	}

}
