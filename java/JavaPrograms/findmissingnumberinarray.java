package JavaPrograms;

public class findmissingnumberinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//there should not be duplicates
		//no need to be sorted order
		//values should be in the range
		
		int a[]= {1,2,3,4,5,6,8,9,10};
		int sum1=0;
		int sum2=0;
		for(int i=0;i<a.length;i++)
		{
			
			sum1=sum1+a[i];
		}
		for(int j=1;j<=10;j++)
		{
			sum2=sum2+j;
			
		}
		int missingnumber=sum2-sum1;
		System.out.println("Missing number is:"+missingnumber);
			
		

	}

}
