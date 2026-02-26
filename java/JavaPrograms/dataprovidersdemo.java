package JavaPrograms;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class dataprovidersdemo {
	WebDriver driver;
	@BeforeClass
	void SetUp()
	{
		System.setProperty("webdriver.chrome.driver", "./")
	}
	@Test
	void logintest()
	{
		
	}
	@AfterClass
	void tearDown()
	{
		
	}

}
