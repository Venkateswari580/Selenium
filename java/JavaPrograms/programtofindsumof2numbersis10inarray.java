package JavaPrograms;

public class programtofindsumof2numbersis10inarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,5,4,6,5,3,7};
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]+a[j]==10)
				{
					System.out.println(a[i]+" "+a[j]);
				}
			}
		}
	}

}
