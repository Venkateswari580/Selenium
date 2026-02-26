package JavaPrograms;

public class countnumberofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=12345054;
		/*int length=String.valueOf(a).length();
		System.out.println(length);
*/
		int count=0;
		while(a>0)
		{
			
			
			a=a/10;
			count++;
					
		}
		
		System.out.println("Numbers in a are:"+count);
	}

}
