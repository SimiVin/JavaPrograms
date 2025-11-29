package oopspackage;

class Students{
	private int stdid;
	private String name;

	public int getStdid() {
		return stdid;
	}

	public void setStdid(int stdid) {
		this.stdid = stdid;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	
}

public class Encapsulation {

	public static void main(String[] args) {
		Students ob=new Students();
		ob.setStdid(100);
		System.out.println(ob.getStdid());
		ob.setName("rahual");
		System.out.println(ob.getName());
		}

}
