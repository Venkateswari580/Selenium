package JavaPrograms;

public class ascendingorderinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//descending order
		int[] a= {15,25,10,5,36};
		
		System.out.println("elements of the array:");
		for (int i=0;i<a.length;i++)
		{
			
			System.out.print(a[i]+" ");
		}
		int temp=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]<a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;					
				}
				
			}
		}
		System.out.println();
		System.out.println("Descending order elements of the array :");
		for (int i=0;i<a.length;i++)
		{
			
			System.out.print(a[i]+" ");
		}
	}

}
