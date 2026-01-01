package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FacebookListTest {

	public static void main(String[] args) {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		
		//WebElement footer = driver.findElement(By.xpath("//div[@class='KxwPGc AghGtd']"));  // first webelement with tagname a]
		//firstlink.click();
		//List<WebElement> alllinks = footer.findElements(By.tagName("a")); 
	//	driver.findElement(By.tagName("jkdnjndjndn"));
		
		//List<WebElement> alllinks = driver.findElements(By.xpath("//ul[@class='uiList pageFooterLinkList _509- _4ki _703 _6-i']/li")); 

		List<WebElement> alllinks = driver.findElements(By.xpath("//div[@id='pageFooterChildren']/ul/li/a")); 
		
		System.out.println(alllinks.size());
		for(int i=0; i<alllinks.size();i++)
		{
			System.out.println(alllinks.get(i).getText());
		}
			
	}

}
