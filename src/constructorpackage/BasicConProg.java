package constructorpackage;

public class BasicConProg {
	
	int stid;
	String name;
	
	public BasicConProg(int stid,String name)
	{
		this.stid=stid;
		this.name=name;
	}
	public void display()
	{
		System.out.println("id " +stid);
		System.out.println("name "+name);
	}

	public static void main(String[] args) {
		
		BasicConProg ob=new BasicConProg(100,"SIMI");
		//System.out.println("id "+ob.stid);
		//System.out.println("name "+ob.name);
		ob.display();
		
		BasicConProg ob1=new BasicConProg(101,"simitha");
		//System.out.println("id "+ob1.stid);
		//System.out.println("name "+ob1.name);
		ob1.display();
		
	}

}
