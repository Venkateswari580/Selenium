package JavaPrograms;

public class Programtoprintlargestwordinstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="India is my country";
		
		String a[]=str.split(" ");
		String longest="";
		String smallest="";
		smallest=longest=a[0];
		
		for(int i=0;i<a.length;i++)
		{	
				
		
				/*else if(a[i].length()<smallest.length())
				{
					smallest=a[i];
					System.out.println("Smallest word is:"+a[i]);
					
				}*/
			if(a[i].length()>a[0].length())
				{
					longest=a[i];
					
				}
			else
			{
				smallest=a[i];
			}
			
			}
	System.out.println("longest word is:"+longest);
	System.out.println("Smallest word is:"+smallest);
	}

}
