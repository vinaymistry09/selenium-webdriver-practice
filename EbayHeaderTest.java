package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class EbayHeaderTest {

	public static void main(String[] args) {

		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.ebay.ca/");  //get size and text for the link
		List<WebElement> ebayh= driver.findElements(By.xpath("//ul[@class='hl-cat-nav__container']/li"));
		System.out.println(ebayh.size());
		
		for(int i=0;i<ebayh.size();i++)
		{
			System.out.println(ebayh.get(i).getText());
			
		}
		

	}

}
