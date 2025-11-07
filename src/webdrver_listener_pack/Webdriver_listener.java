package webdrver_listener_pack;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;

public class Webdriver_listener {
	
	public static void main(String[] args) {
		
		WebDriver originalDriver = new ChromeDriver();
		
		EventCpature listener = new EventCpature();
		
		
		// Decorate the driver with the listener  //attach the listener using EventFiringDecorator
        WebDriver driver = new EventFiringDecorator<>(listener).decorate(originalDriver);
		
		driver.get("https://www.google.com/");
		
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("abccc");
		searchBox.submit();
		

	}

}
