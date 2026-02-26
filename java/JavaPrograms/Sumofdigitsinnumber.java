package JavaPrograms;

public class Sumofdigitsinnumber {

	public static void main(String[] args) {
		int a=123456;
		int temp=0;
		while(a>0)
		{
			int rem=a%10;
			temp=temp+rem;
			a=a/10;
			
		}
		System.out.println("Sum of the digits:"+temp);

	}

}
