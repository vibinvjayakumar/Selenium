package basics;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoExceptions1 {
	
	@Test
	public void elementException() {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		try {
			WebElement searchBox = driver.findElement(By.name("q1"));
			searchBox.sendKeys("hiiiiiii");
			
			
			
		} catch (NoSuchElementException e) {
			System.out.println("Elm not found" + e.getMessage());
		}
		
		finally {
			System.out.println("Finally block executedd");
		}
		
		
		
	}

}
