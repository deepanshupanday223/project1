package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class assertion {
@Test(priority=1)
	void hardmethod1() {
	//Assert.assertEquals(456,456)-- its is passed when both parametre are equal
	Assert.assertEquals(123,123);
}
@Test(priority=2)
void hardmethod2() {
	Assert.assertNotEquals(123,1234);
}
@Test(priority=3)
	void hardmethod3() {
		Assert.assertTrue(10<25);
	}
@Test(priority=4)
void hardmethod4() {
	Assert.assertFalse(10>25);
}
void hardmethod5() {
	Assert.fail();
}
}
