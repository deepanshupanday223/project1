package DROP_DOWN;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_slider {

	public static void main(String[] args) {
WebDriver d = new ChromeDriver();
	d.get("https://testautomationpractice.blogspot.com/");
d.manage().window().maximize();	
Actions act=new Actions(d);	

WebElement slider=d.findElement(By.xpath("//div[@id='slider-range']"));
	act.dragAndDropBy(slider, 70, 20).build().perform();
	}

}
