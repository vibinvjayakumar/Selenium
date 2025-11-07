package basics;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoXpath {
	@Test
	public void launch() throws InterruptedException
	{
	System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.salesforce.com/form/developer-signup/?d=pb");
	Thread.sleep(5000);
	//driver.findElement(By.xpath("//*[@name='CompanyCountry']//parent::div")).click();
	//driver.findElement(By.xpath("//select[@name='CompanyCountry']//child::option[3]")).click();
	//driver.findElement(By.xpath("//select[@name='CompanyCountry']//child::option[@value='AK']")).click();
	}
	

}
