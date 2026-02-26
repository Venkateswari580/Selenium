package JavaPrograms;

public class rotatearraybykpositions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr= {1,2,3,4,5,6,7};
		int k=3;
		int [] reversearr;
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.println(arr[i]);
			
		}
		for(int j=arr.length-1;j>=3;j--)
		{
			System.out.println(arr[j]);
		}

	}

}
