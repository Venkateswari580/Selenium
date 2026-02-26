package JavaPrograms;

public class searchanelementusingbinarysearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//using binary search
		int a[]= {1,2,4,5,6,7};
		int key=1;
		int l=0;
		int h=a.length-1;
		boolean flag=false;
		
		while(l<=h)
		{
			int mid=(l+h)/2;
			if(a[mid]==key)
			{
				System.out.println("element is found");
				flag=true;
				break;
			}
			if(a[mid]>key)
			{
				h=mid-1;
			}
			if(a[mid]<key)
			{
				l=mid+1;
			}
		}
		if(flag==false)
		{
			System.out.println("element not found");
		}
		
	}
}
