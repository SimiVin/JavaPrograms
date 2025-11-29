package oopspackage;

class Values{
	protected String name;
	public String lastname;
	int age;
	private String addr;
	
	public void details(String addr)
	{
		this.addr=addr;
	}
	
	protected void place() {
		System.out.println("kochi");
	}
}

public class AccessModifiers {
	

	public static void main(String[] args) {
		Values ob=new Values();
		ob.name="abcd";
		System.out.println(ob.name);
		ob.lastname="ghuf";
		System.out.println(ob.lastname);
		ob.age=22;
		ob.details("aluva");
		ob.place();
		
	}
}

