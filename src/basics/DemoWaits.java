package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoWaits {

	public String baseUrl = "https://www.amazon.in/";
    String driverPath = "C:\\\\Users\\\\VibinVijayakumar\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe";
    public WebDriver driver;
    public String expected = null;
    public String actual = null;

    @Test
    public void launchBrowser() {
        System.out.println("Launching browser");
        System.setProperty("webdriver.gecko.driver", driverPath);
        driver = new ChromeDriver();
        driver.get(baseUrl);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        driver.findElement(By.linkText("Today's Deals")).click();
    }
	
	
}
