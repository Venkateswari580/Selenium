package JavaPrograms;

public class RemoveJunk {
	public static void main(String args[]) 
			{
		String str="Venky@#142";
		String str2="@#$@!@&#*light weight 24625";
		str=str.replaceAll("[^a-zA-Z]", "");
		str2=str2.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(str);
		System.out.println(str2);
		String str3="How are you";
		str3=str3.replaceAll(" ", "-");
		System.out.println(str3);
		
			}

}
