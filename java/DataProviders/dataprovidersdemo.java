package DataProviders;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovidersdemo {
	WebDriver driver;
	@BeforeClass
	void SetUp()
	{
		System.setProperty("webdriver.chrome.driver", "./BrowserFiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
	}
	@Test(dataProvider="dp")
	void logintest(String email,String pwd) throws InterruptedException
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(200);
		boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		if(status==true) {
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(true);
		}
			else
			{
				Assert.fail();
			}
		}
		
	
	@AfterClass
	void tearDown()
	{
		driver.close();
	}
	@DataProvider(name="dp",indices= {0,3,4})
	Object[][] logindata()
	{
		Object data[][]= {
				{"abc@gmail.com","test@123"},
				{"pavan@gmail.com","test@123"},
				{"siri@gmail.com","test@123"},
				{"Venkateswaridevarakonda580@gmail.com","Venky@123"},
				{"xyz@gmail.com","test@123"}
				
		};
		return data;
		
	}

}
