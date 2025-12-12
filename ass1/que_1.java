//q-1
//Write a program to create a class Car with attributes like brand, model, and price. Create objects of the class and display their details.
package ass1;

class car
{
	String brand;
	String model;
	double price;
}

public class que_1 {
	
	
	public static void main(String[] args) {
		car c1=new car();
		c1.brand="Toyota";
		c1.model="Fortuner";
		c1.price=4500000;
		
		car c2=new car();
		c2.brand="Hyundai";
		c2.model="Creta";
		c2.price=1800000;
		
		
		
		System.out.println("C1 Details:");
        System.out.println("Brand: " + c1.brand);
        System.out.println("Model: " + c1.model);
        System.out.println("Price: ₹" + c1.price);

        System.out.println("\nC2 Details:");
        System.out.println("Brand: " + c2.brand);
        System.out.println("Model: " + c2.model);
        System.out.println("Price: ₹" + c2.price);

	}
}