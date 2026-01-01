package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GoogleSuggestionListTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.google.com/");
		
		driver.findElement(By.name("q")).sendKeys("Canada");
		//Thread.sleep(2000);
        
		List<WebElement> all = driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		
		System.out.println(all.size());
		
		for (int i=0; i<all.size();i++)
		{
			System.out.println(all.get(i).getText());
		}
		
		
		//driver.findElement(By.name("btnK")).click();
		
			
		//type camada on search ox
		//Thread.sleep(2000);
	
		//get size
		//print text
	}

}
