package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IV_Test {
	
	@Test
	public void testAbc()
	{
		WebDriver driver = new ChromeDriver();
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptop");
		
		driver.findElement(By.xpath("//div[@data-cy='title-recipe'][1]")).click();
		
	}

}
