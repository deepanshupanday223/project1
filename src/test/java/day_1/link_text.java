package day_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class link_text {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver(); 
driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=18358026318597609916&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061727&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
driver.manage().window().maximize();
Thread.sleep(2000);
driver.findElement(By.linkText("Fresh")).click();
Thread.sleep(2000);
//driver.findElement(By.linkText("Skip")).click();
//driver.switchTo().alert();
driver.findElement(By.className("a-link-normal")).click();
//partilay link text
driver.findElement(By.partialLinkText("Past")).click();
Thread.sleep(2000);
driver.quit();
}

}
