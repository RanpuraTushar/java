//q-6
//Create a user-defined package mypack containing a class Calculator. Import it into another program and perform basic operations.
package ass1;

import ass1.calculater;

public class que_6 {

	public static void main(String[] args) {
		calculater c = new calculater();
        System.out.println("Sum = " + c.add(5, 3));
        System.out.println("Diff = " + c.sub(5, 3));

	}

}
