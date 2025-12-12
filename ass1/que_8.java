//q-8
//8 Write a program to access an array element out of range and handle ArrayIndexOutOfBoundsException.
package ass1;

public class que_8 {

	public static void main(String[] args) {
		int arr[] = {1, 2, 3};
        try {
            System.out.println(arr[5]); // invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e);
        }

	}

}