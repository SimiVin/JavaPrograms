package oopspackage;

public class ExceptionHandling {

	public static void main(String[] args) {
		
		try {
		int a=20;
		int b=0;
		int c=a/b;
		System.out.println(c);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		System.out.println("hi");
		
		try {
			String name=null;
			System.out.println(name.length());
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		
		System.out.println("hiiiiiiii");
	}

}
