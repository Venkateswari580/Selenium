package JavaPrograms;

import java.util.Arrays;

public class check2arraysareequalornot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int a[]= {10,20,30};
    int b[]= {10,20,30};
  /* boolean status= Arrays.equals(a, b);
   if(status==true)
   {
	   System.out.println("Arrays are equal");
   }
   else
   {
	   System.out.println("Arrays are not equal");
   }
   */
    boolean status=true;
    if(a.length==b.length)
    {
    	for(int i=0;i<a.length;i++)
        {
        	if(a[i]!=b[i])
        	{
        		status=false;
        	}
        }	
    }
    else
    {
    	status=false;
    }
    if(status==true)
    {
    	System.out.println("Arrays are equal");
    }
    else
    {
    	System.out.println("Arrays are not equal");

    }
    

	}

}
