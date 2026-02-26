package SampleProject.SeleniumPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Facebookurlautomation {
	WebDriver driver;
	String Facebook_Url="https://www.facebook.com/";
@BeforeTest
public void SetUp()
{
	System.setProperty("webdriver.chrome.driver", "./browserDriverFiles/chromedriver.exe");
	driver=new ChromeDriver();
}
	@Test
	public void TestFacebook() {
		driver.get(Facebook_Url);
		System.out.println(Facebook_Url);
			
	}


@AfterTest
public void tearDown()
{
	driver.quit();
}
}