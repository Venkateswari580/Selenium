package JavaScriptExecutorDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptexecutoruse {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./chromedriverfiles/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		/*driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement nameelement=driver.findElement(By.xpath("//input[@id='name']"));
		//nameelement.sendKeys("John");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','John')", nameelement);
			

		WebElement maleradiobutton=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", maleradiobutton);
		
		
		driver.close();
		*/
		
		driver.get("https://demo.nopcommerce.com/");
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//scroll by pixel number
		//js.executeScript("window.scrollBy(0,1500)", "");
		//System.out.println(js.executeScript("return window.pageYOffset;"));
		
		//scroll until we find the element
		//WebElement pollelement=driver.findElement(By.xpath("//h2[text()='Community poll']"));
		//js.executeScript("arguments[0].scrollIntoView()", pollelement);
		
		//scroll page end of page
		System.out.println(js.executeScript("window.scrollBy(0,document.body.scrollHeight)"));
		//go back to intial
		Thread.sleep(10);
		System.out.println(js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"));
		
	}

}
