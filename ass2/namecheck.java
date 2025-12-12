//que_6
//Write a Java program that creates a custom exception class called
//InvalidNameException, which is thrown when a user’s name is not “CLOUD”.
package ass2;

import java.util.*;

class InvalidNameException extends Exception {
    InvalidNameException(String message) {
        super(message);
    }
}

public class namecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        try {
            if (!name.equalsIgnoreCase("CLOUD")) {
                throw new InvalidNameException("Invalid Name! Name must be CLOUD.");
            } else {
                System.out.println("Welcome, CLOUD!");
            }
        } catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        }
    }
}

