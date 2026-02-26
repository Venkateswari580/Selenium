package JavaPrograms;

public class Arrayprogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,3,3,4,5,6,6,7,8,9,9};
		int key=10;
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==key)
			{
				System.out.println(i);
			}
			else
			{
				System.out.println("Element not found");
			}
		}
		
	}

}
