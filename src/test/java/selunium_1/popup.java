package selunium_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class popup {

	public static void main(String[] args) {
WebDriver driver= new ChromeDriver();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
driver.get("https://uncodemy.com/");
	driver.manage().window().maximize();
	WebElement popup=driver.findElement(By.xpath("//button[@id='close-chat']"));
	popup.click();
	driver.quit();
	
	}

}
