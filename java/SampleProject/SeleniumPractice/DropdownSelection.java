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



public class DropdownSelection {
	WebDriver driver;
	String applicationUrl="https://www.osmania.ac.in/#gsc.tab=0";
@BeforeTest
public void setUp() {
	System.setProperty("webdriver.chrome.driver","./browserDriverFiles/chromedriver.exe");
	driver=new ChromeDriver();
	driver.navigate().to(applicationUrl);
	driver.manage().window().maximize();
}
@Test
public void Osmanidropdowns() throws IOException {
	//property of block
	WebElement languageblock=driver.findElement(By.id("gtranslate_selector"));
	
	//properties of blockelements
	List<WebElement> languageblockelements=languageblock.findElements(By.tagName("option"));
	int languageblockelementscount=languageblockelements.size();
	System.out.println(languageblockelementscount);
	for(int index=0;index<languageblockelementscount;index++)
	{
		String languagenames=languageblockelements.get(index).getText();
		System.out.println(languagenames);
		
	}
	Select languageselection=new Select(languageblock);
	languageselection.selectByIndex(4);
	languageselection.selectByValue("en|sa");
	languageselection.selectByVisibleText("Urdu");
	File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileUtils.copyFile(screenshot, new File("./osmaniascreenshots/bing.png"));
}

@AfterTest
public void teardown() {
	driver.quit();
}
}

