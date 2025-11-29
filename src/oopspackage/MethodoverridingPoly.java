package oopspackage;

class Mobile{
	public void mobilemethod(){
		System.out.println("differnt mobiles");
	}

}
class Nokia extends Mobile{
	@Override
	public void mobilemethod()
	{
		System.out.println("nokia phones");
		super.mobilemethod();
	}
}
public class MethodoverridingPoly {
	
	
	public static void main(String[] args) {
		Nokia ob=new Nokia();
		ob.mobilemethod();

	}

}
