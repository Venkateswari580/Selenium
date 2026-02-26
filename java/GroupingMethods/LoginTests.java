package GroupingMethods;

import org.testng.annotations.Test;

public class LoginTests {
	@Test(priority=1,groups = {"Sanity"})
	void loginByEmail()
	{
		System.out.println("login by email..");
	}
	@Test(priority=2,groups = {"Sanity"})
	void loginByFacebook()
	{
		System.out.println("login by Facebook..");
	}
	@Test(priority=3,groups = {"Sanity"})
	void loginByTwitter()
	{
		System.out.println("login by Twitter..");
	}

}
