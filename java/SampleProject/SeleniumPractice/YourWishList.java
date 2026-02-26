package SampleProject.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class YourWishList {
	WebDriver driver;
	String ApplicationURL="https://www.amazon.in/";
	@BeforeTest
	public void SetUp()
	{
		System.setProperty("webdriver.chrome.driver", "./browserDriverFiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.navigate().to(ApplicationURL);
		driver.manage().window().maximize();
	}
	@Test
	public void YourWishList() throws InterruptedException
	{
		Thread.sleep(3000);
		//properties of hellosignin
		WebElement hellosignin=driver.findElement(By.xpath("//div[@id='nav-link-accountList']"));
		
		Actions hellosigninaction=new Actions(driver);
		hellosigninaction.moveToElement(hellosignin).build().perform();
		//properties of wishlist
		WebElement wishlist=driver.findElement(By.linkText("Your Wish List"));
		wishlist.click();
		
		
	}
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}


}
