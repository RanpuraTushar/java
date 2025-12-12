//que_9
//Write a Java program to store 10 numbers in an array and use a loop to find that array consist of digit 78.
package ass2;

import java.util.*;

public class Find78 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        boolean found = false;

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] == 78)
                found = true;
        }

        if (found)
            System.out.println("Array contains number 78.");
        else
            System.out.println("Array does not contain number 78.");
    }
}
