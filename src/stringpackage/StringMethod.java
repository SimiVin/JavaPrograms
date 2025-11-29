package stringpackage;

public class StringMethod {

	public static void main(String[] args) {
		String a="Good Morning";
		String b="Good";
		String c="Morning";
		String d="Night";
		String e="good";
		
		//equals
		System.out.println(a.equals(c));
		System.out.println(b.equals(e));
		System.out.println(b.equalsIgnoreCase(e));
		
		//concat
		System.out.println(b.concat(d));
		System.out.println(7+8+a+4+1);
		
		//contains
		System.out.println(a.contains(e));
		System.out.println(a.contains("simi"));
		
		//starts,endswith
		System.out.println(a.startsWith(b));
		System.out.println(a.endsWith(c));
		
		//upper lower
		System.out.println(a.toUpperCase());
		System.out.println(c.toLowerCase());
		
		//charAt
		System.out.println(a.charAt(2));
		
		//trim
		String f="  Good Morning  ";
		System.out.println(f.trim());
		
		//length
		System.out.println(a.length());
		
		//replace
		System.out.println(a.replace("Good", "evening"));
		
		//toCharArray
		String n="Hi World";
		char [] arr=n.toCharArray();
		for (char temp:arr)
		{
			System.out.println(temp);
		}
		
		//split
		String z="String packages program";
		String [] sarr=z.split(" ");
		for(String temp:sarr)
		{
			System.out.println(temp);
		}
	}

}
