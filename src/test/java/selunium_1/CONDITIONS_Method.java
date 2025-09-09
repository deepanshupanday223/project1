package selunium_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CONDITIONS_Method {

	public static void main(String[] args) {
WebDriver driver=new ChromeDriver();
driver.get("https://www.facebook.com/r.php?entry_point=login");
driver.manage().window().maximize();
//isDisplayed
WebElement logo= driver.findElement(By.xpath("//img[@class=\"fb_logo _agiv img\"]"));
		System.out.println(logo.isDisplayed());
//isselected		
		WebElement gender=driver. findElement(By.xpath("//input[@value=\"2\"]"));
		gender.click();
		System.out.println(gender.isSelected());
//isenabled
		WebElement surname=driver.findElement(By.xpath("//input[@aria-label ='Surname']"));
		System.out.println(surname.isEnabled());
	}

}
