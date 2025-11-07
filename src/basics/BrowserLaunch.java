package basics;

import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class BrowserLaunch {


		@Test
		public void launch()
		{
		System.setProperty("webdriver.gecko.driver", "C:\\Users\\VibinVijayakumar\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://demo.guru99.com/test/newtours");
		
		String pageTitle= driver.getTitle();
		System.out.println(pageTitle);
		
		String expPageTitle = "Welcome: Mercury Toursss";
		
		Assert.assertEquals(pageTitle, expPageTitle);
		}

}
