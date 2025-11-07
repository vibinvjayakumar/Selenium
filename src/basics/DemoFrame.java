package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoFrame {
	
	@Test
	public void launchBrowser()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		
		driver.manage().window().maximize();
		
		WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
	    driver.switchTo().frame(frame1);
	    WebElement text1=driver.findElement(By.xpath("//input[@name='mytext1']"));
		text1.sendKeys("selenium");
		
		driver.switchTo().defaultContent();
		
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
	    driver.switchTo().frame(frame2);
	    
	    WebElement text2=driver.findElement(By.xpath("//input[@name='mytext2']"));
		text2.sendKeys("java");
		driver.switchTo().defaultContent();

		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
	    driver.switchTo().frame(frame3);
	    
	    WebElement text3=driver.findElement(By.xpath("//input[@name='mytext3']"));
		text3.sendKeys("javaaaaaaaa");
		driver.switchTo().frame(0);
		
	}

}
