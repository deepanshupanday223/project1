package testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class annotattion{
	@org.testng.annotations.BeforeTest 
	void BeforeTest() {
		System.out.println("before test");
	}
	@AfterTest
void aftertest() {
	System.out.println("after test");
}
	@BeforeSuite
void beforesuit(){
	System.out.println("before suit");
}
	@AfterSuite
void aftersuit() {
	System.out.println("After suit");
}
	@BeforeClass
void beforeclass() {
	System.out.println("before class");
}
	@AfterClass
void afterclass() {
	System.out.println("After class");
}
	@Test(priority=1)
void test1() {
	System.out.println("test 1");
}
	@Test(priority=2)
void test2() {
	System.out.println("test 2");
}
}