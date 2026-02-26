package JavaPrograms;

public class searchanelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Using linear search
int a[]= {10,20,30,40,50};
int key=20;
boolean flag=false;
for(int i=0;i<a.length;i++)
{
	if(key==a[i])
{
		flag=true;
	System.out.println(a[i]+" Element is present in array");
break;
}
	
	
}
if(flag==false)
{
	System.out.println("element not found");
}

	}

}
