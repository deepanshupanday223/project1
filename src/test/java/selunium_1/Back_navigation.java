package selunium_1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Back_navigation {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
Thread.sleep(1000);
driver.navigate().to("https://uncodemy.com/");
Thread.sleep(1000);
driver.navigate().to("https://uncodemy.com/placement");
System.out.println(driver.getCurrentUrl());
Thread.sleep(1000);

driver.navigate().back();
System.out.println(driver.getCurrentUrl());
Thread.sleep(1000);
driver.navigate().forward();
System.out.println(driver.getCurrentUrl());
Thread.sleep(1000);
driver.navigate().refresh();
System.out.println(driver.getCurrentUrl());
Thread.sleep(1000);
driver.close();
	}

}
