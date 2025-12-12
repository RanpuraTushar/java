//q-4
//4 Write a program to demonstrate the use of super keyword to access the parent class variable, constructor and methods.
package ass1;

class Parent {
    String name = "Parent";

    Parent() {
        System.out.println("Parent Constructor");
        System.out.println("-------------------------");
    }

    void show() {
        System.out.println("Parent Method");
        System.out.println("-------------------------");
    }
}

class Child extends Parent {
    String name = "Child";

    Child() {
        super(); 
        System.out.println("Child Constructor");
        System.out.println("-------------------------");
    }

    void display() {
        System.out.println("Parent variable: " + super.name); 
        super.show(); 
        System.out.println("-------------------------");
        System.out.println("Child variable: " + name);
        System.out.println("-------------------------");
    }
}

public class que_4 {

	public static void main(String[] args) {
		Child c = new Child();
        c.display();

	}

}
