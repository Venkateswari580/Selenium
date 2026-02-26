package JavaScriptExecutorDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadfiles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./chromedriverfiles/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		/*WebElement fileuploadelement=driver.findElement(By.xpath("//input[@id=\"filesToUpload\"]"));
		fileuploadelement.sendKeys("E:\\VenkyPractice\\Selenium.txt");
		if(driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li")).getText().equals("Selenium.txt")) {
			System.out.println("File is successfully uploaded");
		}
		else
		{
			System.out.println("upload failed");
		}
		*/
		
		//multiple files
		String file1="E:\\VenkyPractice\\Selenium.txt";
		String file2="E:\\VenkyPractice\\ManualInterviewQuestions.txt";
		WebElement fileuploadelement=driver.findElement(By.xpath("//input[@id=\"filesToUpload\"]"));
		
		fileuploadelement.sendKeys(file1+"\n"+file2);
		

	}

}
