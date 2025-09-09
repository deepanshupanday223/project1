package DROP_DOWN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_click_mouse {

	public static void main(String[] args) {
WebDriver d= new ChromeDriver();
d.get("https://testautomationpractice.blogspot.com/");
d.manage().timeouts().implicitlyWait(Duration.ofSeconds(9));
d.manage().window().maximize();
WebElement dbutton= d.findElement(By.xpath("//button[text()='Copy Text']"));
Actions click= new Actions(d);
click.doubleClick(dbutton).perform();



	}

}
