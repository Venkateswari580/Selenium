package SampleProject.SeleniumPractice;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Handlemultiplewindows {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./chromedriverfiles/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		String Parentwindow=driver.getWindowHandle();
		WebElement newtabelement=driver.findElement(By.xpath("//button[@id='tabButton']"));
		newtabelement.click();
		Set<String> allwindows=driver.getWindowHandles();
		for(String window:allwindows)
		{
			if(!Parentwindow.equals(allwindows))
			{
				Thread.sleep(20);
				driver.switchTo().window(window);
				System.out.println("Switched to new window");
				
				
			}
		}
		Thread.sleep(20);
		driver.switchTo().window(Parentwindow);
		driver.close();
		
	}

}
