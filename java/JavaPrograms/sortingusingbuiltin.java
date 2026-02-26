package JavaPrograms;

import java.util.Arrays;
import java.util.Collections;

public class sortingusingbuiltin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*int a[]= {30,25,10,15,60};
		System.out.println("Array Elements before sorting:"+Arrays.toString(a));
		Arrays.parallelSort(a);
		System.out.println("Array Elements after sorting:"+Arrays.toString(a));*/
		//Approach 2
		/*int a[]= {30,25,10,15,60};
		System.out.println("Array Elements before sorting:"+Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("Array Elements after sorting:"+Arrays.toString(a));*/
		
		//Approach 3:
		Integer a[]= {30,25,10,15,60};
		System.out.println("Array Elements before sorting:"+Arrays.toString(a));
		Arrays.sort(a,Collections.reverseOrder());
		System.out.println("Array Elements after sorting:"+Arrays.toString(a));


	}

}
