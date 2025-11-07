package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoCheckbox {
	
	@Test
    public void checked() throws InterruptedException {

        

        System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
     
        WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://www.classy.org/sso");
    	Thread.sleep(6000);
    	//using assertion to verify isElementdisplayed
    	boolean isElementselected=driver.findElement(By.xpath("//input[@name='remember_me' and @type='checkbox']")).isSelected();
    	System.out.println("iselementdisplayed"+isElementselected);
    	Assert.assertTrue(isElementselected,"element is selected");
     
    	driver.findElement(By.xpath("//input[@name='remember_me' and @type='checkbox']")).click();
    	boolean isElementnotselected=driver.findElement(By.xpath("//input[@name='remember_me' and @type='checkbox']")).isSelected();
    	System.out.println("iselementdisplayed"+isElementnotselected);
    	Assert.assertTrue(isElementselected,"element not clickable");
	}
}
