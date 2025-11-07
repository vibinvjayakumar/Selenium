package webdrver_listener_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.events.WebDriverListener;

public class EventCpature implements WebDriverListener
{

	@Override
	public void afterClick(WebElement element) {
		// TODO Auto-generated method stub
		System.out.println("Clcked on Element"+element);
		
	}

	@Override
	public void beforeClick(WebElement element) {
		// TODO Auto-generated method stub
		System.out.println("Before clicking on"+element);
	}

	@Override
	public void beforeGet(WebDriver driver, String url) {
		// TODO Auto-generated method stub
		System.out.println("Navigating to url"+ url);
	}

	@Override
	public void afterGet(WebDriver driver, String url) {
		// TODO Auto-generated method stub
		System.out.println("Navigated to url"+ url);
	}
	
	
	
	

}
