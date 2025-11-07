package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoAssertion {
	
    @Test
    public void igSignup() throws InterruptedException {

        

        System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
     

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.instagram.com/accounts/emailsignup/");

        Thread.sleep(6000);
        
        //boolean isElementDisplayed = driver.findElement(By.xpath("//*[text()='Logg in with Facebook']")).isDisplayed();
        boolean isElementDisplayed = driver.findElement(By.xpath("//button[contains(text(),'Log in with Facebook')]")).isDisplayed();
        System.out.println("isElementDisplayed = " + isElementDisplayed);

        
        Assert.assertTrue(isElementDisplayed, "Element is not visible");

        boolean isElementEnabled = driver.findElement(By.xpath("//button[text()='Sign up']")).isEnabled();
        System.out.println("Element is now disabled, status = " + isElementEnabled);

        
        Assert.assertFalse(isElementEnabled, "Element is disabled");
        
        
        driver.findElement(By.xpath("//*[@name='emailOrPhone']")).sendKeys("8899112233");
        driver.findElement(By.xpath("//*[@name='fullName']")).sendKeys("vibin");
        driver.findElement(By.xpath("//*[@name='username']")).sendKeys("vibin12ghhghg35555");
        driver.findElement(By.xpath("//*[@name='password']")).sendKeys("vibin123");
        
        boolean isElementEnab = driver.findElement(By.xpath("//button[text()='Sign up']")).isEnabled();
        System.out.println("Element is now enabled, status = " + isElementEnab);

        
        Assert.assertTrue(isElementEnab, "Now Element is Disabled");


        
        
        //driver.quit();
    }
}

