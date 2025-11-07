package basics;

import org.testng.annotations.Test;

public class DemoDependsOnMethod {
	
	@Test
	public void atest()
	{
		System.out.println("A test");
	}
	
	@Test(dependsOnMethods="atest")
	public void btest()
	{
		System.out.println("B test");
	}

}
