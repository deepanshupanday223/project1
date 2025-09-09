package selunium_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GET_Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://uncodemy.com/");//using a get method to open the url on the browser
System.out.println(driver.getTitle());// using to return the title on the page
System.out.println(driver.getPageSource());//its return the source code off the page
System.out.println(driver.getWindowHandle());//return id of the single browser windows



	}

}
