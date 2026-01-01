package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class BestBuyTest {

	public static void main(String[] args) throws InterruptedException {

		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.Bestbuy.ca/en-ca");
		
		//driver.get("https://www.amazon.ca/");
		//hover above singn in , get size and text for the string your lists
		driver.findElement(By.xpath("//span[@data-automation='x-shop']")).click();
		//driver.findElement(By.xpath("//li[@data-automation ='shop'")).click();
		//WebElement electronics=
		//Actions builder= new Actions(driver);
		//builder.moveToElement(electronics).build().perform();
		//builder.click();
		Thread.sleep(3000);
	//div[@data-automation='menu-main-11'])[1]/a
		//List<WebElement> hoverlist = driver.findElements(By.xpath("//div[@class='menu_3LP5u menuActive_3neTn']/div/a"));
		List<WebElement> hoverlist = driver.findElements(By.xpath("//div[@data-automation='menu-main-11'])[1]/a"));
		
		System.out.println(hoverlist.size());
		
		for(int i=0;i<hoverlist.size();i++)
		{
			System.out.println(hoverlist.get(i).getText());
		}
		
	}
}

