package basics;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoAnnotationPriority {
	
	@BeforeTest
	public void atest()
	{
		System.out.println("A test");
	}
	
	@AfterTest
	public void btest()
	{
		System.out.println("B test");
	}
	
	@Test
	public void ctest()
	{
		System.out.println("C test");
	}

}
