package basics;

import org.testng.annotations.Test;

public class DemoTestngPriority {

	
	
	@Test(priority=3)
	public void atest()
	{
		System.out.println("A test");
	}
	
	@Test(priority=1)
	public void btest()
	{
		System.out.println("B test");
	}
	
	@Test(priority=2)
	public void ctest()
	{
		System.out.println("C test");
	}
}
