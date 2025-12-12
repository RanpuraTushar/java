//Q. 3
//Write a program to demonstrate a parameterised constructor that takes arguments.
package ass1;

class Student {
    String name;
    int rollNo;

    // Parameterized constructor
    Student(String n, int r) {
        name = n;
        rollNo = r;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
    }
}

public class que_3 {

	public static void main(String[] args) {
		Student s1 = new Student("Riddhi", 52);
        s1.display();

	}

}