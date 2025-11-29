package oopspackage;

interface TvRemote
{
	public void comapny();
	public void features();
}
	interface SmartTvRemaort extends TvRemote {
		
		public void details();
		
	}
	interface lgtv
	{
		public void coma();
		public void features();
	}
	//multiple inhertance

class Tv implements SmartTvRemaort,lgtv{

	@Override
	public void comapny() {
		System.out.println("hello");
		
	}

	@Override
	public void features() {
		System.out.println("fetaures");
		
	}

	@Override
	public void details() {
		System.out.println("deatils");
		
	}

	@Override
	public void coma() {
		// TODO Auto-generated method stub
		
	}
	
}


public class Interface2Pg {

	public static void main(String[] args) {
		Tv ob=new Tv();
		ob.comapny();
		ob.details();
		ob.features();

	}

}
