//q-2
//Create a class Student with methods to input and display student details using object-oriented principles.
package ass1;



import java.util.Scanner;

class students
{
	String name;
	int rollno;
	double marks;
	
	void inputDeatils()
	{
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Roll No: ");
        rollno = sc.nextInt();
        System.out.print("Enter Marks: ");
        marks = sc.nextDouble();
	}
	
	void displayDetails() 
	{
		System.out.println("***********");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Marks: " + marks);
    }
	
}

public class que_2 {

	public static void main(String[] args) {
		students s1 = new students();
        s1.inputDeatils();
        s1.displayDetails();

	}

}