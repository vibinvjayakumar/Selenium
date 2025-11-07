package basics;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DemoWindowHandling {
	
	@Test
	public void launchBrowser()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.amazon.in");
		
		driver.manage().window().maximize();

		WebElement searchbox = driver.findElement(By.id("twotabsearchtextbox"));
		searchbox.sendKeys("laptop");

		WebElement searchbutton = driver.findElement(By.id("nav-search-submit-button"));
		searchbutton.click();

		WebElement firstproduct = driver.findElement(By.xpath("//div[@role='listitem'][1]"));
		firstproduct.click();
		
		// Store the main (parent) window handle
		String mainwindow = driver.getWindowHandle();
		System.out.println("Main window: " + mainwindow);

		
		Set<String> allWindows = driver.getWindowHandles();
		 System.out.println("all window"+allWindows);
		 
		 for (String childwindow : allWindows) 
		 {
			 if(!childwindow.equals(mainwindow))
			 {
				 driver.switchTo().window(childwindow);

    	    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	    	WebElement product_title=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));
    	    	System.out.println("product title is"+product_title.getText());
    	    	       // driver.quit();
    	    	//driver.close();
			  }
		 }
		 
	}
		

	}


