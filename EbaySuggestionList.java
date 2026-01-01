package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class EbaySuggestionList {

	public static void main(String[] args) throws InterruptedException {
		
		//iphone search
		//size
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.ebay.ca/");
		
		driver.findElement(By.name("_nkw")).sendKeys("iphone");
		Thread.sleep(2000);
		
		List<WebElement> iphonesesrch = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		System.out.println(iphonesesrch.size());
		
		for(int i=0; i<iphonesesrch.size();i++)
		{
			System.out.println(iphonesesrch.get(i).getText());
		}
		
	}

}
