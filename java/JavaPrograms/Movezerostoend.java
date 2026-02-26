package JavaPrograms;

public class Movezerostoend {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="0he00llo";
		String expectedstr="";
		int num=0;
		int consonantcount=0;
		String consonant="";
		String numbers="";
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if((ch>='a' && ch<='z')||(ch>='A' && ch<='Z'))
			{
				consonantcount++;
				consonant=consonant+ch;
				
			}
			else
			{
				num++;
				numbers=numbers+ch;
			}
		}
		expectedstr=consonant+numbers;
		System.out.println(expectedstr);

	}

}
