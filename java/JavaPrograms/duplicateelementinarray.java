package JavaPrograms;

public class duplicateelementinarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"java","c","c++","python","java","c++"};
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println(arr[i]+" is a duplicate element");
				}
			}
		}
		

	}

}
