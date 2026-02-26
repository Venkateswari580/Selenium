package JavaPrograms;

public class Arraytoprintnumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {12,17,20,5,10,35,2};
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a.length;j++)
			{
				if(a[i]<a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("Second smallest number is:"+a[3]);
		System.out.println("Second largest number is:"+a[1]);
	}

}
