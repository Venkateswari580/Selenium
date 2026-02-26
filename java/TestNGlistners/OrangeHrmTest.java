package TestNGlistners;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.AssertJUnit;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(TestNGlistners.Mylistner.class)
public class OrangeHrmTest {

	WebDriver driver;
	@BeforeClass
	public void SetUp() throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "./browserFiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Thread.sleep(3000);
		//driver.navigate().refresh();
	}
	@Test(priority=1)
	public void testlogo()
	{
		boolean status=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		AssertJUnit.assertEquals(status, true);
	}
	@Test(priority=2)
	public void testappurl()
	{
		AssertJUnit.assertEquals((driver.getCurrentUrl()),"https://opensource-demo.orangehrmlive.com/");
	}
	@Test(priority=3,dependsOnMethods={"testappurl"})
	public void testpagetitle()
	{
		AssertJUnit.assertEquals(driver.getTitle(), "OrangeHRM"); 
	}
	@AfterClass
	public void teardown()
	{
		driver.quit();
	}

}
