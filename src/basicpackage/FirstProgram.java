package basicpackage;

public class FirstProgram {

	public static void main(String[] args) {
	    //System.out.println("Simi");
	    //System.out.println("mca");                                                    
	    //System.out.println("Anagamaly");
	    FirstProgram obj=new FirstProgram();
	    obj.add();
	    obj.sub();
	    obj.mul();
	    obj.div();
	}
	public void add() {
		int a=10;
		int b=70;
		int c;
		c=a+b;
		System.out.println("addition "  + c);
	}
	public void sub() {
		int a=40;
		int b=30;
		int c=a+b;
		System.out.println("subtract" +c);
	}
	public void mul() {
		int a=20;
		int b=2;
		int c=a*b;
		System.out.println("multiplication" +c);

	}
	
	public void div() {
		int a=20;
		int b=5;
		int c=a/b;
		System.out.println("division" +c);

	}
}
             