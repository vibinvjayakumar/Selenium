package basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DemoAlert1 {
	
	@Test
	public void simpleAlert() throws InterruptedException
	{
	
	System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    //driver.get("https://demo.guru99.com/test/delete_customer.php");
    
    driver.get("https://www.selenium.dev/documentation/webdriver/interactions/alerts/");
	//Simple Alert
	JavascriptExecutor js = (JavascriptExecutor) driver;
	//execute js for alert
	
	
	js.executeScript("alert('Sample Alert');");
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.alertIsPresent());
	
	
	Alert alert = driver.switchTo().alert();
	String text = alert.getText();
	assertEquals(text,"Sample Alert");
	//Press the OK button
	Thread.sleep(5000);
	alert.accept();
	
	Thread.sleep(5000);
	
	System.out.println("..........");
	js.executeScript("confirm('Are you sure?');");
	wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	wait.until(ExpectedConditions.alertIsPresent());
	alert = driver.switchTo().alert();
	String text2 = alert.getText();
	text2 = alert.getText();
	
	System.out.println(alert.getText());
	Thread.sleep(5000);
	
	assertEquals(text2,"Are you sure??444");
	alert.dismiss();
	
	

	}

	private void assertEquals(String text, String string) {
		// TODO Auto-generated method stub
		
	}
}
