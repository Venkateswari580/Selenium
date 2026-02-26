package SampleProject.SeleniumPractice;

import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import collections.ArrayList;

public class Handlingmultiplewindows {
	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "./BrowserFiles/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		WebElement newtabelement=driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']"));
		newtabelement.click();
		Set<String> windowIds=driver.getWindowHandles();
		//list approach
		/*List<String> windowlist=new java.util.ArrayList<>(windowIds);
		String parentId=windowlist.get(0);
		String childId=windowlist.get(1);
		
		driver.switchTo().window(childId);
		System.out.println(driver.getTitle());
		driver.switchTo().window(parentId);
		System.out.println(driver.getTitle());
		*/
		
		//2nd approach
		for(String winid:windowIds)
		{
			String title=driver.switchTo().window(winid).getTitle();
			if(title.equals("OrangeHRM")||title.equals("someothertitle"))
			{
				//System.out.println(driver.getCurrentUrl());
				driver.close();
			}
		}
	}

}
