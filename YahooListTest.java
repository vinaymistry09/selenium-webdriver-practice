package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class YahooListTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Treding now size 10
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://ca.yahoo.com/");
List<WebElement> allTreanding = driver.findElements(By.xpath("//div[contains(@class,'c-list O(n) D(b)')]/div"));  //div[@class='bd']/a
		
		System.out.println(allTreanding.size());
		
		for (int i=0; i<allTreanding.size();i++)
		{
			System.out.println(allTreanding.get(i).getText());
		}
		
		
	}

}
