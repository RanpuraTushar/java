package Inheritance;

class Jg{
	
	public void hello()
	{
		System.out.println("Hello from JG");
	}
}
class Cloud extends Jg implements It,Sst
{
	public void hello()
	{
		System.out.println("Hello from CLOUD");
	}
	
	public void printName() {
		System.out.println("Hello from SST");

	}

	@Override
	public void streams() {
		// TODO Auto-generated method stub
		
	}

		
	}


public class Overriding {

	public static void main(String[] args) {
		Cloud c1=new Cloud();
		c1.hello();
		c1.streams();
		c1.printName();

	}

}
