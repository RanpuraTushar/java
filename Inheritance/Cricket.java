package Inheritance;

class IndianCricketTeam{
	IndianCricketTeam()
	{
		System.out.println("from India constructor");	

	}
	void teamMembers()
	{
	System.out.println("from India");	
	}
	
}
class Vk extends IndianCricketTeam{
	Vk()
	{
		super();
//		System.out.println("from The VK constructor");	

	}
	void teamMembers()// over riding
	{
		super.teamMembers();
		System.out.println("from The VK");	
	
	}
	void trophies()// over loading
	{
		System.out.println("Trophies from The VK");	

	}
	void trophies( String test)// overloading
	{
		System.out.println("Trophies test from The VK");	

	}
	
}
public class Cricket {

	public static void main(String[] args) {
		Vk v1=new Vk();
		
		v1.teamMembers();
		v1.trophies("India vs Aus");

	}

}
