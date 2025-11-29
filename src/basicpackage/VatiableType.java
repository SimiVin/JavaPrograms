package basicpackage;

public class VatiableType {
	int a=122;//instance variable
	static String b="hi";//static variable

	public static void main(String[] args) {
		VatiableType obj=new VatiableType();
		System.out.println(obj.a);
		
		System.out.println(VatiableType.b);
		
		obj.add();

	}
	public void add()
	
	{
		int a=10;//local variable
		System.out.println(a);
	}

}
