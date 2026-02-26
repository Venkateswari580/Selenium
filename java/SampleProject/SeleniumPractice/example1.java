package SampleProject.SeleniumPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class example1 {
	WebDriver driver;

	@BeforeTest
	public void SetUp()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Ryuga\\eclipse-workspace\\SeleniumPractice\\browserDriverFiles\\chromedriver.exe");
		 driver=new ChromeDriver();
		driver.get("http://google.com");
	}
	@Test
	public void GoogleHomePage_Title()

	{
		String homepagetitle=driver.getTitle();
		System.out.println(homepagetitle);
	}
	@Test
	public void TestHomePage_Title()
	{
		String expectedHomePage_Title="Google";
		System.out.println("The expected home page title is:" +expectedHomePage_Title);
		String actualHomePageTitle=driver.getTitle();
		System.out.println("The actual home page title is:" +actualHomePageTitle);
		if(actualHomePageTitle.equals(expectedHomePage_Title))
		{
			System.out.println("google home page title matched");
		}
		else
		{
			System.out.println("google home page title not matched");
		}
	}
	
	@AfterTest
public void tearDown()
{
		driver.quit();
		
}


}
