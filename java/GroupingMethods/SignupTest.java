package GroupingMethods;

import org.testng.annotations.Test;

public class SignupTest {
	@Test(priority=1,groups= {"Regression"})
	void SignupByEmail()
	{
		System.out.println("Signup by email..");
	}
	@Test(priority=2,groups= {"Regression"})
	void SignupByFacebook()
	{
		System.out.println("Signup by Facebook..");
	}
	@Test(priority=3,groups= {"Regression"})
	void SignupByTwitter()
	{
		System.out.println("Signup by Twitter..");
	}
}
