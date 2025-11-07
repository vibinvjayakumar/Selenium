package robot_pack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoFileUpload {
	WebDriver driver;
	
	@BeforeTest
	public void launchBrowser()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://online2pdf.com");
		 
	}
	
	@Test
	public void show() throws AWTException, InterruptedException
	{
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)");
		
		WebElement selectfiles = driver.findElement(By.xpath("//*[@id=\"div_file_box0_0\"]/div/div[1]/table/tbody/tr/td/div[1]/button"));
	
		Thread.sleep(5000);
		Actions a = new Actions(driver);
		a.moveToElement(selectfiles).click().build().perform();
		
		StringSelection sel = new StringSelection("C:\\Users\\VibinVijayakumar\\Downloads\\images\\sample.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
		
		Robot robot = new Robot();
		robot.delay(2000);

		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"main_window\"]/form/div[4]/button")).click();
	
	
	}
	

}
