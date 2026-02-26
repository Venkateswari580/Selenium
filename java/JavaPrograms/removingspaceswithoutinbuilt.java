package JavaPrograms;

public class removingspaceswithoutinbuilt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello Java";
		
		StringBuilder sb=new StringBuilder();
	for(char c:str.toCharArray())
{
	
	if(c!=' ')
	{
	sb.append(c);
	}
}
		System.out.println(sb.toString());

	}

}
