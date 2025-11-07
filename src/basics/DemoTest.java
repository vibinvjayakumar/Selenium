package basics;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class DemoTest {
	
	@Test
	
	public void display()
	{
		System.out.println("hiiii");
	}

	@Test
	public void calc()
	{
		int sum1 = 10+20;
		assertEquals(30, sum1);
		System.out.println("after assertion");
	}
}
