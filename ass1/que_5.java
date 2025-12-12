//q-5
//Write a program to create an abstract class Shape with an abstract method area(). Implement Circle and Rectangle classes.
package ass1;

abstract class Shape {
    abstract void area(); // abstract method
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    void area() {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    void area() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}

public class que_5 {

	public static void main(String[] args) {
		Shape c = new Circle(5);
        Shape r = new Rectangle(4, 6);

        c.area();
        r.area();
	}

}