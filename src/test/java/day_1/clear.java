package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

final class clear {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://www.facebook.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
WebElement login =driver.findElement(By.name("email"));
login.sendKeys("newuser");
Thread.sleep(1000);
driver.findElement(By.name("pass")).sendKeys("password");
Thread.sleep(2000);
login.clear();
Thread.sleep(2000);
login.sendKeys("user123");
	}

}
