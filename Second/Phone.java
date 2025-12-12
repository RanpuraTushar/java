package Second;

public class Phone implements Games {
String company;
String model;
int size;
int price;
	
Phone()
{
System.out.println("Hello I am from constructor");	
}
Phone(String brandName)
{
System.out.println("Hello I am from constructor "+brandName);	
}

 public static void printDetails(String company)
 {
	 System.out.println("Comapny name is "+ company);
 }
 @Override
 public void ableToPlay() {
	 System.out.println("In phone we cane play games");
	
 }

}
