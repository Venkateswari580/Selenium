package JavaPrograms;

public class repeatedandnonrepeatedcharacterinstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Welcome java";
		int count=0;
		for(int i=0;i<=str.length()-1;i++)
		{
			
			for(int j=0;j<str.length();j++)
			{
				if(str.charAt(i)==str.charAt(j))
				{
					count++;
				}
			}
			if(count==1)
			{
				System.out.println("First non repeating character is:"+str.charAt(i));
				}
			else if(count>1)
			{
				System.out.println("First repeating character is:"+str.charAt(i));
				break;
			}
	
		}
		
	}

}
