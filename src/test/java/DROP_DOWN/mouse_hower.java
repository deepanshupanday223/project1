package DROP_DOWN;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mouse_hower {

	public static void main(String[] args) {
WebDriver driver = new ChromeDriver();
	//driver.get("https://uncodemy.com/");
	//driver.manage().window().maximize();
	//Actions act=new Actions(driver);
	//act.moveToElement(driver.findElement(By.xpath("//span[@id='categoriesBtn']"))).build().perform();
	driver.get("https://testautomationpractice.blogspot.com/#");
driver.manage().window().maximize();
Actions click=new Actions(driver);
click.moveToElement(driver.findElement(By.xpath("//button[@class='dropbtn']"))).build().perform();

	}

}
