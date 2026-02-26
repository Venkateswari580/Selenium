package JavaPrograms;

public class occurenceofcharacters {

	public static void main(String[] args) {
		String str1="Java is object oriented programming language";
		int result=str1.length()-str1.replaceAll("o", "").length();
		System.out.println(result);

	}

}
