package xpath_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class single_xpath {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
Thread.sleep(2000);
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys("deepanshu");
driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys("123456789");
driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
Thread.sleep(2000);
driver.quit();
	}

}
