package xpath_locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class web_elements {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
	
	driver.get("https://medimention.com/");
	driver.manage().window().maximize();
	
	List<WebElement> name= driver.findElements(By.xpath("//input[@name=\"name\"]"));
	name.get(0).sendKeys("first name");
	Thread.sleep(2000);
	name.get(1).sendKeys("second name");
	Thread.sleep(2000);
	driver.quit();
	
	}

}
