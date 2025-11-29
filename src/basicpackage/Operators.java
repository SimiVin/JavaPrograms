package basicpackage;

public class Operators {

	public static void main(String[] args) {
		
		System.out.println("Arithamatic operators");
		System.out.println("--------------");
		int a=20,b=5;
		System.out.println("a+b= "+(a+b));
		System.out.println("a-b= "+(a-b));
		System.out.println("a*b= "+(a*b));
		System.out.println("a/b= "+(a/b));
		System.out.println("a%b= "+(a%b));
		
		System.out.println("Assignment operators");
		System.out.println("--------------");
		int c=a;
		System.out.println("c=a "+c);
		System.out.println("a+=b "+(a+=b));//a=a+b=25
		System.out.println("a-=b "+(a-=b));//a=a-b=20
		
		System.out.println("Realational operators");
		System.out.println("----------------");
		System.out.println("a==b " +(a==b));
		System.out.println("a!=b " +(a!=b));
		System.out.println("a<b" +(a<b));
		System.out.println("a>b" +(a>b));
		System.out.println("a<=b" +(a<=b));
		System.out.println("a>=b" +(a>=b));
		
		System.out.println("Logical operators");
		System.out.println("----------------");
		String un="abc",pwd="abc123";
		System.out.println((un=="abc")&&(pwd=="abc123"));
		System.out.println((un=="abc")&&(pwd=="abc1234"));
		System.out.println((un=="abcd")||(pwd=="abc123"));
		System.out.println((un=="abcd")&&(pwd=="abc1234"));
		System.out.println(!(un=="abc"));//false
		System.out.println(!(un=="abcd"));//true
		
		System.out.println("Unary operators");
		System.out.println("----------------");
		int d=10;
		System.out.println(d++);//10 post increment
		System.out.println(d);//11
		System.out.println(++d);//12 pre increment
		System.out.println(d--);//12 decrement
		System.out.println(--d);//10
	}
	
}
