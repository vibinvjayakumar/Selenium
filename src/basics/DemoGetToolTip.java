package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class DemoGetToolTip {
	
	@Test
	public void tooltipTest() throws InterruptedException {
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://jqueryui.com/tooltip/");

	 
	    driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

	    WebElement ageInput = driver.findElement(By.id("age"));

	    Actions actions = new Actions(driver);
	    actions.moveToElement(ageInput).perform();

	    Thread.sleep(2000);
	   
	    String tooltipText = ageInput.getDomAttribute("title");
	    System.out.println("Tooltip text: " + tooltipText);

	}

}
