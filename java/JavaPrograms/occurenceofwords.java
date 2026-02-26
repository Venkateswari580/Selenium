package JavaPrograms;

import java.io.ObjectOutputStream.PutField;
import java.util.HashMap;
import java.util.Map;

public class occurenceofwords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   /* String str="I am learning learning java java java is programming";
    HashMap<String, Integer> map=new HashMap<String,Integer>();
    int count=1;
    String arr[]=str.split(" ");
    for(int i=0;i<arr.length;i++)
    {
    	if(!map.containsKey(arr[i]))
    	{
    		map.put(arr[i], count);
    	}
    	else
    	{
    		map.put(arr[i], map.get(arr[i])+1);
    	}
    }
    for(String x:map.keySet())
    {
    	System.out.println("The count of word:"+x+" = "+map.get(x));
    }
	}
	*/
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		String str="hello how how are are you guys guys";
		HashMap<String, Integer> map=new HashMap<String,Integer>();
		int count=1;
		String arr[]=str.split(" ");
		for(int i=0;i<arr.length;i++)
		{
			if(!map.containsKey(arr[i]))
			{
				map.put(arr[i], count);
			}
			else
			{
				map.put(arr[i], map.get(arr[i])+1);
			}
		}
		for(String x:map.keySet())
		{
			System.out.println("The count of word:"+x+"="+map.get(x));
		}

}
}