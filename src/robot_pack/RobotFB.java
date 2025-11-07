package robot_pack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class RobotFB {
	
	
	@Test
	public void show() throws AWTException, InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/login/");
		
		
		Robot robot = new Robot();
		//robot.keyPress(KeyEvent.VK_TAB);
		 
		 
		driver.findElement(By.name("email")).sendKeys("abcc");
		Thread.sleep(4000);
		robot.keyPress(KeyEvent.VK_TAB);
		driver.findElement(By.id("pass")).sendKeys("abccc");
		Thread.sleep(4000);
		robot.keyPress(KeyEvent.VK_ENTER);
		
		
	}

}

