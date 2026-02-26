package JavaPrograms;

public class Numberofevenandodddigits {

	public static void main(String[] args) {
		int a=135678;
		int evencount = 0;
		int oddcount=0;
		while(a>0)
		{
			int rem=a%10;
			if(rem%2==0) {
				evencount++;
			}
			else
			{
				oddcount++;
			}
			a=a/10;
			
		}
		System.out.println("number of even numbers:"+evencount);
		System.out.println("number of odd numbers:"+oddcount);
		
	}
		

	}


