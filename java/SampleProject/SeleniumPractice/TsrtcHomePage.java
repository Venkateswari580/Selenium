package SampleProject.SeleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TsrtcHomePage {
	WebDriver driver;
	String ApplicationURL="https://www.apsrtconline.in/oprs-web/guest/home.do?h=1";
	@BeforeTest
	public void setUp()
	{
		System.setProperty("webdriver.chrome.driver", "./browserDriverFiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.navigate().to(ApplicationURL);
		driver.manage().window().maximize();
				
	}
	@Test
	public void TSRTCLinks() throws InterruptedException
	{
		//properties of headerblock
		WebElement headerblock=driver.findElement(By.xpath("//div[@class='menu-wrap']"));
	//properties of links
		List<WebElement> tsrtchomepagelinks=headerblock.findElements(By.tagName("a"));
		int tsrtchomepagelinkscount=tsrtchomepagelinks.size();
		System.out.println("Number of links in homepage are:"+tsrtchomepagelinkscount);
		for(int index=0;index<tsrtchomepagelinkscount;index++)
		{
			String tsrtcblocklistname=tsrtchomepagelinks.get(index).getText();
			System.out.println(index+ "-"+tsrtcblocklistname);
			tsrtchomepagelinks.get(index).click();
			String currentUrl=driver.getCurrentUrl();
			System.out.println(currentUrl);
			driver.navigate().back();
			Thread.sleep(3000);
			headerblock=driver.findElement(By.xpath("//div[@class='menu-wrap']"));
			tsrtchomepagelinks=headerblock.findElements(By.tagName("a"));
		}
	}
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}

}
