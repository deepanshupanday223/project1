package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class parabank_register {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://parabank.parasoft.com/parabank/index.htm");
driver.manage().window().maximize();
WebElement register= driver.findElement(By.xpath("//*[@id=\"loginPanel\"]/p[2]/a"));
register.click();
Thread.sleep(2000);
WebElement firstname=driver.findElement(By.xpath("//input[@id=\"customer.firstName\"]"));
firstname.sendKeys("admin");
WebElement surname=driver.findElement(By.xpath("//input[@id=\"customer.lastName\"]"));
surname.sendKeys("admin");
driver.findElement(By.id("customer.address.street")).sendKeys("delhi");
driver.findElement(By.id("customer.address.city")).sendKeys("NEW DELHI");
driver.quit();
	}

}
