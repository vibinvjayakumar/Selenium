package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class demoCssList {
	
	
	@Test
	public void show() throws InterruptedException
	{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://jqueryui.com/selectable/");
	//switch to frame
	driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
	//locate all selectable list items
	List<WebElement> items = driver.findElements(By.cssSelector("#selectable li"));
	//create Actions class object for mouse interactions	
	Actions actions = new Actions(driver);
	//click and drag from item 1 to item 4
	//continous selection clickAndHold   moveToElement  used
	actions.clickAndHold(items.get(0))    //item1  -->start element
	.moveToElement(items.get(3))       //item4  -->end
	//.release()
	.build()
	.perform();
	}

}
