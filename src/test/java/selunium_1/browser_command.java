package selunium_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class browser_command {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.get("https://parabank.parasoft.com/");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.close();          // to close all pages
//driver.quit();         // to close current page

	}

}
