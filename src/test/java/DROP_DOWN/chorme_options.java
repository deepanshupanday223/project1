package DROP_DOWN;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class chorme_options {

	public static void main(String[] args) {
		ChromeOptions option=new ChromeOptions();
		option.addArguments("--headless=new");
		WebDriver d = new ChromeDriver(option);
        d.get("https://uncodemy.com/");
        d.manage().window().maximize();
	String name=d.getTitle();
	System.out.println(name);
	
	}

}
