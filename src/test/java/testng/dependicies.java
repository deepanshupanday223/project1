package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class dependicies {
@Test(priority=1)	
void method1() {
	System.out.println("singup");
}
@Test(priority=2,dependsOnMethods= {"method1"})
	void method2() {
	System.out.println("login");
Assert.assertTrue(false);	


}
@Test(priority=3,dependsOnMethods= {"method2"})
	void method3() {
		System.out.println("add to cart");
	}
@Test(priority=4,dependsOnMethods= {"method1","method2"})
	void method4() {
		System.out.println("logout");
	}
}

