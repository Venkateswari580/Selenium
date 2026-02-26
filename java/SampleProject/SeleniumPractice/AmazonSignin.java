package SampleProject.SeleniumPractice;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonSignin {
	WebDriver driver;
	String ApplicationURL="https://www.amazon.in/";
	@BeforeTest
	public void SetUp()
	{
		System.setProperty("webdriver.chrome.driver", "./chromedriverfiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.get(ApplicationURL);
		driver.manage().window().maximize();
	}
	
	@Test
	public void Amazonsignoperation() throws InterruptedException
	{
		Thread.sleep(20);
		WebElement signinwebelement=driver.findElement(By.xpath("//div[@id='nav-link-accountList']"));
		Actions signinaction=new Actions(driver);
		signinaction.moveToElement(signinwebelement).build().perform();
				
	}
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}

}
