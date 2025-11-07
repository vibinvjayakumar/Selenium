package TestNG_listener_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class Testcases {
	
	public WebDriver driver;
	 
	@Test
	public void launchbrowser() throws InterruptedException
	{
	
	  driver=new ChromeDriver();
	  driver.get("http://www.amazon.in");
	  
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("window.scrollBy(0,400)");
	  driver.findElement(By.xpath("//html/body/div[1]/div[2]/div[2]/div[1]/div[2]/div/div[3]/a")).click();
	  js.executeScript("window.scrollBy(0,700)");
	  Thread.sleep(4000);
	  System.out.println("end of testng listener class");
	  //driver.get("http://www.google.in");

	}
	 
	@Test
	public void TestToPass() {
	System.out.println("this method to test passed");
	 
	}

	
}
