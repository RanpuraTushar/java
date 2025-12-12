//q-7
//Write a program to find the maximum element in a single-dimensional array.
package ass1;

public class que_7 {

	public static void main(String[] args) {
		int arr[] = {10, 25, 5, 89, 45};
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }

        System.out.println("Maximum = " + max);

	}

}