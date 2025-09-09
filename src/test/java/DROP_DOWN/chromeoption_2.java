package DROP_DOWN;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class chromeoption_2 {

	public static void main(String[] args) {
		ChromeOptions option = new ChromeOptions();
		option.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
		
WebDriver d = new ChromeDriver(option);
d.get("https://www.facebook.com/");
	}

}
