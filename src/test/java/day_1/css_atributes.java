package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class css_atributes {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://medimention.com/");
driver.manage().window().maximize();
driver.findElement(By.cssSelector("input[id='contact-name']")).sendKeys("deepanshu");
Thread.sleep(1000);
driver.findElement(By.cssSelector("input[id='contact-email']")).sendKeys("abcd@gmail.com");
Thread.sleep(1000);
driver.findElement(By.cssSelector("input[id='contact-phone']")).sendKeys("9868781332");
Thread.sleep(1000);
driver.findElement(By.cssSelector("textarea[id='contact-message']")).sendKeys("hello medimention kindly contact on this number");
Thread.sleep(1000);
driver.findElement(By.cssSelector("button[class='btn btn-inverse btn-submit']")).click();
Thread.sleep(4000);
driver.quit();
	}

}
