package selunium_1;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigation_methods {

	public static void main(String[] args) throws MalformedURLException {
WebDriver driver = new ChromeDriver();
// Navigation.to used to reach out the particular URL
//driver.navigate().to("https://uncodemy.com/"); // 1st method
//2nd method 
URL obj= new URL("https://uncodemy.com/");
driver.navigate().to(obj);
//imp how to use URL and navigate.to
//driver.get is only accept string type
//navigate.to is accept in string as well as object format
	
	
	
	
	}

}

