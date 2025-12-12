package assignment;

public class One {

	public static void main(String[] args) {
 int arr[]= {5,10,15,20,25};
 int remove=20;
 int newArr[]= new int[5];
 
 for(int i=0; i<= arr.length-1; i++)
 {
	 if(arr[i]!=remove)
	 {
		 newArr[i]=arr[i];
		 System.out.println(newArr[i]);

	 }
 }

 
	}

}
