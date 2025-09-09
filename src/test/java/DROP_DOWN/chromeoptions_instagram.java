package DROP_DOWN;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class chromeoptions_instagram {

	public static void main(String[] args) {
ChromeOptions insta =new ChromeOptions();
insta.addArguments("--headless=new");
WebDriver d=new ChromeDriver(insta);
d.get("https://www.instagram.com/accounts/login/?hl=en");
d.manage().window().maximize();
String name=d.getTitle();
//System.out.println(name);
if(name.equals("instagram")) {
	System.out.println("test case pass");
}
else {System.out.println("test case fail");
}
	}

}
