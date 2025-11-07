package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoGetAttribute {
	
	@Test
	public void show() throws InterruptedException {
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(3000);

	    WebElement username = driver.findElement(By.name("username"));
	    
	    String placeholder = username.getDomAttribute("placeholder");
	    System.out.println("Placeholder is: " + placeholder);
	    
	    if (placeholder.equals("Username")) {
	        System.out.println("valid Placeholder!");
	    } else {
	        System.out.println("Placeholder is not valid!");
	    }
	    
	}
	

}
