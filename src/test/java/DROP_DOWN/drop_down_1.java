package DROP_DOWN;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class drop_down_1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
driver.manage().window().maximize();
driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("new delhi 123456");
WebElement dropdown= driver.findElement(By.xpath("//select[@id='country']"));
	Select country=new Select(dropdown);
	Thread.sleep(2000);
	//country.selectByValue("japan");
	//country.selectByIndex(7);
	List <WebElement>count= country.getOptions();
	System.out.println(count.size());
	for(int i=0;i<count.size();i++) {
		System.out.println(count.get(i).getText());
	}
	Thread.sleep(2000);
	driver.quit();
	
	
	}

}
// drop down select by value/or by index
//dropdownsize & dropdown value