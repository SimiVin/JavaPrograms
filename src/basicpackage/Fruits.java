package basicpackage;

public class Fruits {
	
	String colur;
	int price;
	static String shopname="dsfruits";

	public static void main(String[] args) {
		
		Fruits orange= new Fruits();
		System.out.println(orange.colur="orange");
		System.out.println(orange.price=130);
		System.out.println(Fruits.shopname);
		
		Fruits apple=new Fruits();
		System.out.println(apple.colur="red");
		System.out.println(apple.price=140);
		System.out.println(Fruits.shopname);
		
		Fruits grapes=new Fruits();
		System.out.println(grapes.colur="blue");
		System.out.println(grapes.price=210);
		System.out.println(Fruits.shopname);
		
		Fruits mango=new Fruits();
		System.out.println(mango.colur="yellow");
		System.out.println(mango.price=180);
		System.out.println(Fruits.shopname);
	}
	
}
