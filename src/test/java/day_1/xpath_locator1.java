package day_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class xpath_locator1 {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new EdgeDriver();// open browser
driver.get("https://www.facebook.com/");// open website
driver.manage().window().maximize();
Thread.sleep(2000);
driver.manage().window().minimize();
	}

}
