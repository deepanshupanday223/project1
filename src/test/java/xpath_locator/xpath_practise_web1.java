package xpath_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xpath_practise_web1 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
driver.get("https://www.amazon.in/");
driver.manage().window().maximize();
Thread.sleep(2000);
WebElement arrow= driver.findElement(By.id("twotabsearchtextbox"));
arrow.sendKeys("one plus nord 5");
Thread.sleep(2000);
WebElement searchbutton = driver.findElement(By.id("nav-search-submit-button"));
searchbutton.click();
Thread.sleep(2000);
driver.findElement(By.xpath("//img[@alt=\"OnePlus Nord 5 | Snapdragon 8s Gen 3 | Stable 144FPS Gaming | Dual 50MP Flagship Camera | Powered by OnePlus AI | 8GB + 25...\"]")).click();
driver.findElement(By.xpath("//button[@name=\"submit.addToCart\"][@type=\"button\"][@id=\"a-autoid-1-announce\"]")).click();
Thread.sleep(2000);
driver.findElement(By.xpath("//input[@name=\"proceedToRetailCheckout\"]")).click();
Thread.sleep(5000);
driver.quit();
}
}