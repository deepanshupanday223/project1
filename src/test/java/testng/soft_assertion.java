package testng;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class soft_assertion {
SoftAssert sa=new SoftAssert();
@Test(priority=1)
void softmethod1() {
	sa.assertEquals(123, 123);
	
}
@Test(priority=2)
void softmethod2() {
	sa.assertAll();
}
/*difference btw hard and soft asserttion
hard assertion stop complaing the code if it is fail on other hand soft assertion excute completely after fail also.

*/












}
