package JavaPrograms;

public class countwordsinstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub\
		String 	str="Learn java programming language";
		int count=1;
		for(int i=0;i<str.length()-1;i++)
		{
			if((str.charAt(i)==' ') && (str.charAt(i+1)!=' '))
			{
				count++;
			}
		}
		System.out.println("Number of words in string:"+count);

	}

}
