package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TDListTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.td.com/ca/en/personal-banking");  //get size and text for the footer

		Thread.sleep(2000);
		List<WebElement> tdfooter = driver.findElements(By.xpath("//ul[@class='cmp-footer__links']/li"));
		
		System.out.println(tdfooter.size());
		for(int i=0;i<tdfooter.size();i++)
		{
			System.out.println(tdfooter.get(i).getText());
		}
		
	}

}
