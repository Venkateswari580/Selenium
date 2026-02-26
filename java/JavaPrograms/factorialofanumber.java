package JavaPrograms;

import java.util.Scanner;

public class factorialofanumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	/*	Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		long factorial=1;
		for(int i=a;i>=1;i--)
		{
			
		factorial=i*factorial;
		
		}
		System.out.println("Factorial of a number is:"+factorial);
*/
		
		int b=9;
		long factorial=1;
		for(int i=1;i<=b;i++)
		{
			factorial=factorial*i;
			
		}
		System.out.println("Factorial of a number is :"+factorial);
	}

}
