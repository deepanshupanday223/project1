package selunium_1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alret_Msg {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
	Thread.sleep(2000);
	driver.switchTo().alert().accept();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
	Thread.sleep(2000);
	driver.switchTo().alert().dismiss();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
	Alert myalert= driver.switchTo().alert();
	myalert.sendKeys("my name is deepanshu");
	Thread.sleep(2000);
	myalert.accept();
	//driver.quit();
	
	}

}
