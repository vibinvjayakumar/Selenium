package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoCSSLocator {
	
	
	 @Test
	    public void launch() {
	        System.setProperty("webdriver.chrome.driver",
	                "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        driver.get("http://demo.guru99.com");
	        
	        driver.findElement(By.xpath("//*[@id=\"navbar-brand-centered\"]/ul/li[6]")).click();
	        //driver.findElement(By.xpath("//input[@name='password' and @type='password']")).sendKeys("Mobile");
	        //driver.findElement(By.xpath("//input[@name='password' or @type='password']")).sendKeys("Mobile");
	        //driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("Mobile");
	        //driver.findElement(By.xpath("//input[@name='password'] and @type='text']")).sendKeys("Mobile");
	        //driver.findElement(By.xpath("//input[contains(@name,'submit')]")).click();
	        //driver.findElement(By.xpath("//input[@name='password' and @type='password']")).sendKeys("Mobile");
	        
	        //driver.findElement(By.xpath("//a[text()='Home']"));
	        //driver.findElement(By.xpath("//a[contains(text(),'Car Rentals')]")).click();
	        //driver.findElement(By.xpath("//a[contains(text(),'Home')]")).click();
	        
	       /*
	        driver.get("https://www.amazon.in/");
	        driver.findElement(By.xpath("/html/body/div[1]/header/div/div[1]/div[2]/div/form/div[2]/div[1]/input")).sendKeys("Mobile");
	        driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
	        
	     
	        driver.findElement(By.cssSelector("input[name^='user']")).sendKeys("tes");
	        driver.findElement(By.cssSelector("input[name$='word']")).sendKeys("tes");
	        driver.findElement(By.cssSelector("input[name*='bmi']")).click();
	               
	        //driver.manage().window().maximize();
	        //driver.get("https://www.facebook.com/");
	        //driver.get("https://www.google.com/");
	        driver.findElement(By.cssSelector("input[name='email'][type='text']")).sendKeys("44444444");
	        
	        

	        driver.get("https://www.facebook.com/");
	        driver.findElement(By.cssSelector("#email")).sendKeys("55555");
	        */
	        
	        
	 }

}
