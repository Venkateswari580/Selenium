package SampleProject.SeleniumPractice;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;


public class OrangeHRMLoginTest {
	WebDriver driver;
	String ApplicationURL="https://www.facebook.com/";
	@BeforeTest
	public void SetUp()
	{
		System.setProperty("webdriver.chrome.driver", "./browserDriverFiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(ApplicationURL);
	}
	@Test
	public void orangehrmlogintest() throws InterruptedException
	{
		//email element properties
		Thread.sleep(3000);
		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
		email.sendKeys("Admin123@gmail.com");
		//password element properties
		String passwordTestData="admin123";
		 By passwordlocator=By.xpath("//input[@id='pass']");
		WebElement password=driver.findElement(passwordlocator);
		password.sendKeys(passwordTestData);
		//login properties
	WebElement loginbutton=driver.findElement(By.xpath("//button[@name='login']"));
	loginbutton.click();
	}
@AfterTest
public void tearDown() {
	driver.quit();
}

}
