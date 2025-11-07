package keywordDriven_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Methods {
	
	
	public static WebDriver driver;
	 
	public static void openBrowser() {

		// TODO Auto-generated method stub

		System.out.println("hellooo....web page launching with firefox");
 
		//System.setProperty("webdriver.gecko.driver", "C:\\Users\\Faculty 1\\Desktop\\selenium\\geckodriver-v0.34.0-win64\\geckodriver.exe");

		 driver = new ChromeDriver();

	    //navigating to particular page

	}
 
	public static void navigate() {

		// TODO Auto-generated method stub

		driver.get("http://demo.guru99.com/test/newtours/");	}
 
	public static void input_username() {

		// TODO Auto-generated method stub

		 driver.findElement(By.name("userName")).sendKeys("mercury");

	}
 
	public static void input_Password() {

		// TODO Auto-generated method stub

			     driver.findElement(By.name("password")).sendKeys("mercury");

			}
 
	public static void click_login() throws InterruptedException {

		// TODO Auto-generated method stub

		  driver.findElement(By.name("submit")).click();

		  Thread.sleep(2000);

	}
 
	public static void verify_login() {

		// TODO Auto-generated method stub

		String pagetitle=driver.getTitle();

		System.out.println("title is"+pagetitle);

		Assert.assertEquals(pagetitle,"Login: Mercury Tours");

	}
 
	public static void closebrowser() {

		// TODO Auto-generated method stub

		driver.quit();

	}
 

}
