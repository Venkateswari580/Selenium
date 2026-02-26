package GroupingMethods;

import org.testng.annotations.Test;

public class Paymenttest {
	@Test(priority=1,groups= {"Sanity","regression","functional"})
	void Paymentinrupees()
	{
		System.out.println("PAyment in rupees");
	}
	@Test(priority=2,groups= {"Sanity","regression","functional"})
	void Paymentindollars()
	{
		System.out.println("PAyment in dollars");
	}

}
