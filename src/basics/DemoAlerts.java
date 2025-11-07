package basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoAlerts {
	@Test
	public void simpleAlert() throws InterruptedException
	{
	
	System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    driver.get("https://demo.guru99.com/test/delete_customer.php");
    
    driver.findElement(By.name("submit")).click();
    
    Thread.sleep(5000);
    
    Alert alert=driver.switchTo().alert();
    
    String alertmessage=driver.switchTo().alert().getText();
    
    System.out.println(alertmessage);
    Thread.sleep(5000);
    
    alert.dismiss();
    
    
    //alert.accept();
    
    /*
    Alert alert2=driver.switchTo().alert();
    
    String alertmessage2=driver.switchTo().alert().getText();
    
    System.out.println(alertmessage2);
    Thread.sleep(5000);
     
    alert2.accept();
    */
    
    
    
     

  
    
    
    
	}

}
