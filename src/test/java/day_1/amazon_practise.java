package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon_practise {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://www.amazon.in/");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.id("twotabsearchtextbox")).sendKeys("tshirts");
Thread.sleep(2000);
driver.findElement(By.id("nav-search-submit-button")).click();


driver.manage().window().minimize();
	}

}
