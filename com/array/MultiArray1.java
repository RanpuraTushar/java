package com.array;

public class MultiArray1 {

	public static void main(String[] args) {
		 int[][] marks;
		 
		 marks=new int[1][4];
		 // data type[row's size] [column's size]
		 
//		 marks[0][0]=45; //index
//		 marks[0][1]=40;
//		 marks[0][2]=42;
//		 marks[0][3]=49;
//		 int sub1=45;
//		 int sub2=40;
//		 int sub3=42;
//		 int sub4=49;
		 
		 //to add value
		 for(int i=0; i<1;i++)
		 {
			 for(int j=0;j<4;j++)
			 {
				 marks[i][j]=5*(j+1);
			 }
		 }
		 //to print a value
		 for(int i=0; i<1;i++)
		 {
			 for(int j=0;j<4;j++)
			 {
				 System.out.println("value of marks["+i+"]["+j+"] " 
						 +marks[i][j]);			 }
		 }
		 
//		 System.out.println("first value " 
//				 +marks[0][0]);
//		 System.out.println("second value " 
//				 +marks[0][1]);
//		 System.out.println("third value " 
//						 +marks[0][2]);
//		System.out.println("fourth value " 
//								 +marks[0][3]);

	      
	}

}
