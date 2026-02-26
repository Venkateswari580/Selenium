package JavaPrograms;

public class ReverseEachwordinstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String s="Java Programming language";
	 String words[]=s.split(" ");
	String reversestring="";
	 for(String w:words)
	 {
		 String reverseword="";
		 for(int j=w.length()-1;j>=0;j--)
		 {
			 reverseword=reverseword+w.charAt(j);
		 }
		 reversestring=reversestring+reverseword+" ";
	 }
	 System.out.println(reversestring);
	

	}

}
