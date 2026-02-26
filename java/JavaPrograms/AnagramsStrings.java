package JavaPrograms;

import java.util.Arrays;

public class AnagramsStrings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="listen";
		String s2="silent";
		System.out.println(isAnagram(s1, s2));

	}
	public static boolean isAnagram(String s1,String s2)
	{
		if(s1==null|| s2==null)
		{
		return false;
		}
		if(s1.length()!=s2.length())
		{
		return false;
		}
		char [] charArray1=s1.toCharArray();
		char [] charArray2=s2.toCharArray();
		Arrays.sort(charArray1);
		Arrays.sort(charArray2);
		return new String(charArray1).equals(new String(charArray2));
	
	}

}
