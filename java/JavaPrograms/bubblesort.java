package JavaPrograms;

import java.util.Arrays;

public class bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {4,20,10,5,3,100};
		System.out.println("Array elements before sorting:"+ Arrays.toString(a));
		for(int i=0;i<a.length-1;i++)//number of passes
		{
			for(int j=0;j<a.length-1;j++)//for iterations
			{
				int temp=0;
				if(a[j]>a[j+1])
				{
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("Array Elements after sorting:" + Arrays.toString(a));

	}

}
