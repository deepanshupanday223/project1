package DROP_DOWN;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Ingonito_Chrome {

	public static void main(String[] args) {
ChromeOptions option= new ChromeOptions();
	option.addArguments("--incognito");
	WebDriver driver=new ChromeDriver(option);
	driver.get("https://www.facebook.com/?stype=lo&jlou=AfcYh8ImrKMGc9ifCYeDDIHY_bhicDiTXrV4cW_uD0od6riMGEzru5OsovXIXraPlFN4QeFIyPSBOLfhgAEqx0JFg9UWUecy5a2MWJE6seBs9Q&smuh=39268&lh=Ac-ax0EFMo2CfKb4&aik=cimwLxdYvQmBtVEe-jxgAA");
	System.out.println(driver.getTitle());
	}

}
