package JavaPrograms;

public class Largestof3numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a=50;
int b=75;
int c=10;
/*if(a>b && a>c) {
	System.out.println("a is the largest number");
}
else if(b>a && b>c)
{
	System.out.println("b is largest");
}
else {
	System.out.println("c is largest");
}
*/
//Teranary operator
int largest=a>b?a:b;
int largest2=c>largest?c:largest;
System.out.println("The largest number is "+largest2);
	}

}
