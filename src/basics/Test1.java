package basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Test1 {

	@Test
    public void testA() {
        System.out.println("Running Test A");
        Assert.fail("Test A failed");  // Simulating a failure
    }
 
    @Test(dependsOnMethods = {"testA"})
    public void testB() {
        System.out.println("Running Test B");
    }
}
