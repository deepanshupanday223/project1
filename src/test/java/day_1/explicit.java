package day_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class explicit {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
	WebDriverWait mywait= new WebDriverWait(driver,Duration.ofSeconds(9));
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	WebElement username=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@Placeholder='Email address or phone number']")));
username.sendKeys("admin1");
WebElement password=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@Placeholder='Password']")));
password.sendKeys("qwerty");
WebElement button=mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy']")));
button.click();
	/*
	 *disavantages
	 *its is condition based it work effectively with condition
	 *finding element is inclusive (for some condition)
	 *it will be wait for condition will true then consider the time
	 *we need to write multiple statement for the multiple elements
	 */
	}

}
