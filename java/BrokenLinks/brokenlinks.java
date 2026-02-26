package BrokenLinks;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.sql.Connection;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class brokenlinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//	System.setProperty("webdriver.chrome.driver", "./chromedriverfiles/chromedriver.exe");
     // WebDriver driver=new ChromeDriver();
   /*   int numberofbrokenlinks=0;
      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
      driver.get("http://www.deadlinkcity.com/");
      driver.manage().window().maximize();
      List<WebElement> links=driver.findElements(By.tagName("a"));
      System.out.println("Total number of links:"+links.size());
      for(WebElement linkelement:links)
      {
    	  //verify if href attribute is present
    	  String hrefattribute=linkelement.getAttribute("href");
    	  if(hrefattribute==null &&hrefattribute.isEmpty())
    	  {
    		  System.out.println("Not possible to check");
    		  continue;
    	  }
    	  //hit url to server
    	  try {
    	  URL linkurl=new URL(hrefattribute);//convert string to url
   HttpURLConnection conlinkurl= (HttpURLConnection) linkurl.openConnection();//open connection to url
   conlinkurl.connect();//connect to server
  if( conlinkurl.getResponseCode()>=400)
  {
	  System.out.println(hrefattribute+"==>It is a broken link");
	  numberofbrokenlinks++;
  }
    	
  else
  {
	  System.out.println(hrefattribute+"==>It is not a broken link");
  }
    	  }
    	  catch(Exception e) {
    		  
    	  }
      }
System.out.println("Number of broken links are:"+numberofbrokenlinks);
*/
      
      
      
      
      
      
      
      
      
      System.setProperty("webdriver.chrome.driver", "./BrowserFiles/chromedriver.exe");
      WebDriver driver=new ChromeDriver();
      int numberofbrokenlinks=0;
      driver.manage().window().maximize();
      driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
      driver.get("http://www.deadlinkcity.com/");
      
    List<WebElement> brokenlinks=driver.findElements(By.tagName("a"));
     int linkcount=brokenlinks.size();
     System.out.println("total number of links"+linkcount);
      for(WebElement linkelement:brokenlinks)
      {
    	 String  hrefattribute=linkelement.getAttribute("href");
    	  if(hrefattribute==null && hrefattribute.isEmpty())
    	  {
    		  System.out.println("not possible to check");
    		  continue;
    	  }
    	  try {
    		  URL linkurl =new URL(hrefattribute);
    		  HttpURLConnection urlconnection=(HttpURLConnection) linkurl.openConnection();
    		  urlconnection.connect();
    		  if(urlconnection.getResponseCode()>=400)
    		  {
    			  System.out.println(hrefattribute+"-->It is a broken link");
    			  numberofbrokenlinks++;
    		  }
    		  else
    		  {
    			  System.out.println(hrefattribute+"-->Not a broken link");
    		  }
    	  }
    		  catch (Exception e) {
    			  
				// TODO: handle exception
			}
    	  }
    	  
      System.out.println("Number of brokenlinks are"+numberofbrokenlinks);
      
      
      }
	
      
      
      
      
      
      
      
      
      
	}


