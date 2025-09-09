package selunium_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class practise_alert {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new EdgeDriver();

driver.get("https://www.irctc.co.in/nget/train-search");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.switchTo().alert().dismiss();
WebElement popup=driver.findElement(By.xpath("//img[@id='disha-banner-close']"));
	popup.click();
	Thread.sleep(2000);
	//driver.findElement(By.xpath(""))
	Thread.sleep(2000);
	}

}
