package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day1 {
	WebDriver driver;
	
@Test(priority=1)
void openapplication() {
driver = new ChromeDriver();
driver.get("https://www.facebook.com/");	

}
@Test(priority=2)
void login() {
	driver.findElement(By.xpath("//input[@placeholder='Email address or phone number']")).sendKeys("username");
driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("qwerty");
//driver.findElement(By.xpath("//button[text()='Log in']")).click();
}


}
