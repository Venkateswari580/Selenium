package JavaPrograms;

public class revereseanumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*	int b=0;
		int a=12345;
		while(a>0)
		{

		b=(b*10)+(a%10);
		a=a/10;
		
		
		}
		System.out.println("reverse of a number is:"+b);
			*/	
		int a=7896;
		StringBuffer rev;
		StringBuffer sb=new StringBuffer(String.valueOf(a));
		rev=sb.reverse();
		System.out.println("Number after reverse:"+rev);
	}


	}


