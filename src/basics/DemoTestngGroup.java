package basics;

import org.testng.annotations.Test;

public class DemoTestngGroup {
	
	@Test(groups={"Smoke","Regression"})
	public void atest()
	{
		System.out.println("A test");
	}
	
	@Test(groups="Smoke")
	public void btest()
	{
		System.out.println("B test");
	}
	
	@Test(groups="abc")
	public void ctest()
	{
		System.out.println("C test");
	}

}
