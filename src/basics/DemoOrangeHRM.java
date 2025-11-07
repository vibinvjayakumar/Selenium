package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoOrangeHRM {
	

    //String driverPath = "C:\\\\Users\\\\VibinVijayakumar\\\\Downloads\\\\chromedriver-win64\\\\chromedriver-win64\\\\chromedriver.exe";

    WebDriver driver;
    WebDriverWait wait;
	    @BeforeClass
	    public void setupBrowser() {
	        System.out.println("BeforeClass: Launching the browser");

	        System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	        driver = new ChromeDriver();
	        wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	        driver.manage().window().maximize();
	        driver.get("https://opensource-demo.orangehrmlive.com/");
	    }

	    @BeforeMethod
	    public void loginToApplication() {

	        System.out.println("BeforeMethod: Logging in to the application");

	        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
	        WebElement loginBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type='submit']")));

	        username.sendKeys("Admin");
	        password.sendKeys("admin123");
	        loginBtn.click();
	    }

	    @Test(priority = 1)
	    public void verifyHomePageTitle() {
	        System.out.println(" Test1: Verifying home page title");
	        String title = driver.getTitle();
	        System.out.println("Page title is: " + title);
	    }

	    @Test(priority = 2)
	    public void verifyUserProfileVisible() {
	        System.out.println("Test2: Verifying user profile icon visibility");
	        boolean profileIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-userdropdown-name"))).isDisplayed();
	        System.out.println("Profile icon displayed: " + profileIcon);
	    }
	    
	    @AfterMethod
	    public void logoutFromApplication() {
	        System.out.println("AfterMethod: Logging out from the application");
 
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-userdropdown-name"))).click();
	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Logout']"))).click();
	    }
 
	    @AfterClass
	    public void closeBrowser() {
	        System.out.println("AfterClass: Closing the browser");
	        //driver.quit();
	    }

}
