package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class YahooSuggestionListTest {

	public static void main(String[] args) throws InterruptedException {
		// open yahoo
		// type canada in search box
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://ca.yahoo.com/");
		driver.findElement(By.name("p")).click();
		driver.findElement(By.name("p")).sendKeys("canada");
		Thread.sleep(2000);
		
		List<WebElement> canadasearch = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		System.out.println(canadasearch.size());
		
		for(int i=0; i<canadasearch.size();i++)
		{
			System.out.println(canadasearch.get(i).getText());
		}
	}

}
