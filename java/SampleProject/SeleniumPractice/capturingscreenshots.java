package SampleProject.SeleniumPractice;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class capturingscreenshots {
	WebDriver driver;
	String applicationUrl="https://www.osmania.ac.in/#gsc.tab=0";
	
	@BeforeTest 
	public void Setup()
	{
		System.setProperty("webdriver.chrome.driver", "./browserDriverFiles/chromedriver.exe");
		driver=new ChromeDriver();
		driver.get(applicationUrl);
		driver.manage().window().maximize();
		
	}
	@Test
	public void Capturingscreenshots() throws IOException
	{
		WebElement headerlocator=driver.findElement(By.id("gtranslate_selector"));
		List<WebElement> languageelements=headerlocator.findElements(By.tagName("option"));
		int languageelementscount=languageelements.size();
		System.out.println("The number of lanuguages :"+languageelementscount);
		for(int index=0;index<languageelementscount;index++)
		{
			String languageelementnames=languageelements.get(index).getText();
			System.out.println("languagename are:"+languageelementnames);
			Select languagedropdown=new Select(headerlocator);
			languagedropdown.selectByIndex(index);
			File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenshot, new File("./Screenshots"+languageelementnames+".png"));
		}
	}
	@AfterTest
	public void tearDown()
	{
		driver.quit();
	}

}
