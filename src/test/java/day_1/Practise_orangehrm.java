package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practise_orangehrm {

	public static void main(String[] args) throws InterruptedException {
WebDriver d=new ChromeDriver();
	d.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	d.manage().window().maximize();
	Thread.sleep(2000);
	d.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("admin");
	WebElement password=d.findElement(By.xpath("//input[@placeholder='Password']"));
	password.sendKeys("admin123");
	d.findElement(By.xpath("//button[@type='submit']")).click();
	Thread.sleep(2000);
	WebElement admin=d.findElement(By.xpath("//span[text()='Admin']"));
	admin.click();
	
	}

}
