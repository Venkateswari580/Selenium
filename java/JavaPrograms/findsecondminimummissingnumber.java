package JavaPrograms;

public class findsecondminimummissingnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              int [] a= {9,3,5,1,6};
              int sum1=0;
              int sum=0;
              for(int i=0;i<a.length-1;i++)
              {
            	  sum1=sum1+a[i];
              }
              for(int j=1;j<=9;j++)
              {
            	  sum=sum+j;
              }
              int missingnumber=sum-sum1;
              System.out.println(missingnumber);
	}

}
