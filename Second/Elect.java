package Second;

public class Elect {

	public static void main(String[] args) {
		
		Watch w1=new Watch();
		Watch w2=new Watch("windows","lumia535","grey",20000);

		w1.brand="iPhone";
		w1.model="16";
		w1.color="black";
		w1.price=20000;
		w1.details();
		w2.details();


//		Watch w1=new Watch();
//		w1.printDetails("Windows");

//		Phone p1; // create reference instance
//		p1= new Phone();
//		p1=new Phone("iPhone");
//		p1.printDetails("Samsung");//object 
//		Phone p2;
//		p2=new Phone(2);
//		p2.printDetails("iPhone");//object 

	}

}
