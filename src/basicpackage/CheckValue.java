package basicpackage;

public class CheckValue {

	public static void main(String[] args) {
		
		//check values are equal
		int a=45;
		int b=23;
		System.out.println(a==b);
		
		//swapping
		int c=20;
		int d=30;
		int f;
		f=c;//20
		c=d;//30
		d=f;//20
		System.out.println("value after swaap " +c+ "to" +d );
		System.out.println("value after swaap " +d+ "to" +c );
		
		//swap without using 3ed variable
		int a1=10;
		int a2=20;
		a1=a1+a2;//10+20=30
		a2=a1-a2;//30-20=10
		a1=a1-a2;//30-10=20
		System.out.println("value after swwap " +a1+ "to" +a2);
		
		//2ed digit of a no
		int b1=18;
		int b2=b1%10;
		System.out.println("second digit of 18 is " +b2);
		
		}

}
