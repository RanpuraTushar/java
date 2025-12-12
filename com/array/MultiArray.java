package com.array;

public class MultiArray {

	public static void main(String[] args) {
        int[][] marks;
        
        marks = new int[1][3];
        
        
        marks[0][0] = 49;
        marks[0][1] = 48;
        marks[0][2] = 47;
        
        // Display the values using index
        System.out.println("arr[0][0] = " + marks[0][0]);
        System.out.println("arr[0][1] = " + marks[0][1]);
        System.out.println("arr[0][2] = " + marks[0][2]);
        
     // Array Intialised and Assigned
        int[][] arr = { { 1, 2 }, { 3, 4 } };

      	// Printing the Array
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
          	System.out.println();
    	}
        
        
        int[][] a = {
        	      {1, 2, 3}, 
        	      {4, 5, 6, 9}, 
        	      {7}, 
        	};
	}

}
