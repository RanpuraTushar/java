package Second;

public class Watch  implements Games{
	String model;
	String brand;
	String color;
	int price;
	
	public Watch()
	{
		model="s20";
		brand="Samsung";
		color="Moonlight";
		price=40000;	
	}	

	public void details()
	{
		System.out.println("Model is "+model);
		System.out.println("Brand is "+brand);
		System.out.println("Color is "+color);
		System.out.println("Price is "+price);
	}
	public Watch(String model,	String brand,String color,int price)
	{
	
		this.model=model;
		this.brand=brand;
		this.color=color;
		this.price=price;
	}

	@Override
	public void ableToPlay() {
		System.out.println("We can't play games in watch");
	}



}
