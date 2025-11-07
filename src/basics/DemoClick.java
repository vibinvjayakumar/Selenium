package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class DemoClick {
	
	@Test
	public void show() throws InterruptedException
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://jqueryui.com/selectable/");
	
	//switch to frame
	driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
	List<WebElement> items = driver.findElements(By.cssSelector("#selectable li"));
	
	WebElement item1=items.get(1);
    WebElement item5=items.get(4);
	WebElement item6=items.get(5);	
	Actions actions = new Actions(driver);
	actions.keyDown(org.openqa.selenium.Keys.CONTROL)  //use Actions with CONTROL key for non continous selection,hold down the ctrl key
	.click(item1)
	.click(item5)
	.click(item6)
	.keyUp(org.openqa.selenium.Keys.CONTROL)    //release the key using key up
	.build()
	.perform();
	}

}
