package testng;

import org.testng.annotations.Test;

public class grouping_tstng {
	@Test(priority=1,groups={"snaity"})
	
void singup() {
	System.out.println("i sing up");
	
}
	@Test(priority=2,groups= {"sanity"})
void singin() {
	System.out.println("i sing in");
	
}
	@Test(priority=3,groups= {"regression"})
void addtocart() {
	System.out.println("i added to cart");
	
}
	@Test(priority=4,groups= {"smoke"})
void logout() {
	System.out.println("i logout");
	
} 
}
