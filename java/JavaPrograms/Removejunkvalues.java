package JavaPrograms;

public class Removejunkvalues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="hello@!##U*&&**(";
		String afterjunk=str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println("String after removing junk:"+afterjunk);
		
		String str1="heloo  welcome  to  java";
		System.out.println(str1.replaceAll("\\s", ""));
		

	}

}
