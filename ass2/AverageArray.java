//que_8
//Write a Java program to store 10 numbers in an array and use a loop to calculate and print the average of all elements.
package ass2;

import java.util.*;

public class AverageArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int sum = 0;

        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        double avg = (double) sum / arr.length;
        System.out.println("Average = " + avg);
    }
}
