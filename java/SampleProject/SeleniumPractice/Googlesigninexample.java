package SampleProject.SeleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Googlesigninexample {
	WebDriver driver;
	String ApplicationUrl="https://www.google.com/";
@BeforeTest

public void Setup()

{
	System.setProperty("webdriver.chrome.driver", "./browserDriverFiles/chromedriver.exe");
	driver=new ChromeDriver();
	driver.navigate().to(ApplicationUrl);
	driver.manage().window().maximize();
}
@Test
public void Googlesignin()
{
	//signin properties
	//WebElement signinelement=driver.findElement(By.linkText("Sign in"));
	WebElement signin=driver.findElement(By.partialLinkText("Sign"));
	String signintext=signin.getText();
	System.out.println("The Text of the signin element is "+signintext);
	String signin1attribute=signin.getAttribute("class");
	System.out.println("The attribute value of signin related to class is "+signin1attribute);
	String signin2attribute=signin.getAttribute("href");
	System.out.print("The attribute value of signin related to href is "+signin2attribute);
	//signinelement.click();
	signin.click();
	
}
@AfterTest
public void tearDown() {
	driver.quit();
}
}
