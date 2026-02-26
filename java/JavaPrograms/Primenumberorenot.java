package JavaPrograms;

public class Primenumberorenot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//number should be >1
		//number should be divisible by 1 and itself
		
		int a=100;
		
      for(int i=1;i<=a;i++)
      {
    	  int count=0;
    		  for(int j=1;j<=i;j++)
    		  {
    			
    			  if(i%j==0) {
    				  count++;
    			  }
    			  
    		  }
    		  if(count==2)
    		  {
    			  System.out.print(" "+i);
    		  }
    
    		  
    	  }
      }
    	 
      }

	


