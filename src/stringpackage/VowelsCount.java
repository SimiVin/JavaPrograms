package stringpackage;

public class VowelsCount {

	public static void main(String[] args) {
		String a="luminar technolab";
		
		int count=0;
		
		char [] arr=a.toCharArray();
		for (char temp:arr)
		{
			if(temp == 'a' || temp== 'e' || temp== 'i' || temp=='o' || temp== 'u')
			{
				count++;
			}
		}
		System.out.println("count is "+count);
	}

}
