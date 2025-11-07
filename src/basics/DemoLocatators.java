package basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoLocatators {

    @Test
    public void launch() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.amazon.in/");
        //driver.manage().window().maximize();
        
        driver.findElement(By.partialLinkText("Deals")).click();
        
        
        /*         
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        int linkCount = allLinks.size();
        System.out.println(linkCount);
        
       for(WebElement link : allLinks)
       {
    	   System.out.println(link.getText());
       }
        
        
        
        
        WebElement searchBox =   driver.findElement(By.className("gLFyf"));
        searchBox.sendKeys("abc");
        
        WebElement serachButton = driver.findElement(By.className("gNO89b"));
        serachButton.sendKeys(Keys.ENTER);
        //serachButton.click();
 
        driver.get("https://www.facebook.com/");
        driver.findElement(By.id("email")).sendKeys("abc");
        driver.findElement(By.name("pass")).sendKeys("21111");
 */

        //driver.quit();
    }
}
