//q-9
//Write a program to demonstrate try-catch-finally by reading an integer from the user. Handle invalid input with exception and print a message in finally.
package ass1;

import java.util.Scanner;

public class que_9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter number: ");
            int n = sc.nextInt();
            System.out.println("You entered: " + n);
        } catch (Exception e) {
            System.out.println("Invalid input!");
        } finally {
            System.out.println("Program finished.");
        }

	}

}