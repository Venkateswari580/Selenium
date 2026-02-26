package JavaPrograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DuplicateElementsinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
/*int arr[]= {1,2,3,1,3,5,6};
for(int i=0;i<=arr.length-1;i++)
{
	for(int j=i+1;j<arr.length;j++)
	{
		if(arr[i]==arr[j])
		{
			System.out.println("Duplicate elements are:"+arr[i]);
		}
	}
}*/
		
		
		
		List<String> duplicateelements=new ArrayList<>();
		duplicateelements.add("Hello");
		duplicateelements.add("How");
		duplicateelements.add("Sai");
		duplicateelements.add("Sri");
		duplicateelements.add("Venky");
		duplicateelements.add("Hello");
		duplicateelements.add("Venky");
		System.out.println("List with duplicates:"+duplicateelements);
		Set<String> removeduplicates=new HashSet<>(duplicateelements);
		List<String> Withoutduplicates=new ArrayList<>(removeduplicates);
		System.out.println("List without duplicates:"+Withoutduplicates);
		
		
		
	}

}
