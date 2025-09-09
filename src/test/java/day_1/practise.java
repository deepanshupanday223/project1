package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practise {

	public static void main(String[] args) throws InterruptedException {

WebDriver driver = new ChromeDriver();
driver.get("https://www.instagram.com/");
driver.manage().window().maximize();
Thread.sleep(2000);

WebElement email=driver.findElement(By.name("username"));
email.sendKeys("123456789");
Thread.sleep(3000);
email.clear();
Thread.sleep(3000);
email.sendKeys("234567");
driver.findElement(By.name("password")).sendKeys("passsword"); 
Thread.sleep(2000);
driver.findElement(By.id("x9f619 xjbqb8w x78zum5 x15mokao x1ga7v0g x16uus16 xbiv7yw x1xmf6yo x1e56ztr x11hdunq x11gldyt x1n2onr6 x1plvlek xryxfnj x1c4vz4f x2lah0s xdt5ytf xqjyukv x1qjc9v5 x1oa3qoh x1nhvcw1"));
Thread.sleep(2000);
driver.manage().window().minimize();
	}

}
