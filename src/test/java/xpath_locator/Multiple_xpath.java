package xpath_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_xpath {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@name=\"username\"][@placeholder=\"Username\"]")).sendKeys("Admin");
//and x-path locator
driver.findElement(By.xpath("//input[@type=\"password\" and @name =\"password\"]")).sendKeys("admin123");
driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
Thread.sleep(5000);
driver.quit();
	}

}
