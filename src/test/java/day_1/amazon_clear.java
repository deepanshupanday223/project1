package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon_clear {

	public static void main(String[] args) {
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=12557649785059271342&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061645&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
WebElement textbox= driver.findElement(By.id("twotabsearchtextbox"));
textbox.sendKeys("shirt");
WebElement searchbutton = driver.findElement(By.id("nav-search-submit-button"));
searchbutton.click();
WebElement search2 = driver.findElement(By.id("twotabsearchtextbox"));
search2.clear();
//textbox.clear();
search2.sendKeys("shoes");
search2.click();

	}

}
