package JavaPrograms;

public class reverseastring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Hello world";
		StringBuffer str2=null;
		/*for(int i=0;i<str1.length();i++)
		{
			str2=str1.charAt(i)+str2;
			
		}
		System.out.println(str2);
		*/
		StringBuffer sb=new StringBuffer(str1);
		str2=sb.reverse();
		System.out.println(str2);
	}
	

}
