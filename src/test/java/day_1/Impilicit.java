package day_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Impilicit {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']")).sendKeys("white shoes");
	driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
	driver.close();
	
	}

}
/*
 * advantages 
 * single time delcatraion
 * it will not wait for the max time if the element available before that
 * appilcable for the all the element
 * easy to use
 * disadvantages
 * if max time is not sufficent it will give exceptions*/
 */