package DROP_DOWN;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Right_button_click {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver= new ChromeDriver();
	driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	WebElement rbutton=driver.findElement(By.xpath("//span[text()='right click me']"));
	//driver.findElement(By.xpath(""))
	Actions click=new Actions(driver);
	click.contextClick(rbutton).perform();
	}

}
