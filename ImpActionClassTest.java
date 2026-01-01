package selenium;

import java.awt.Desktop.Action;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.*;

public class ImpActionClassTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.ebay.ca/");
		
		WebElement electronics=driver.findElement(By.linkText("Electronics"));
		
		Actions builder= new Actions(driver);
		builder.moveToElement(electronics).build().perform();
		Thread.sleep(3000);
		
		List<WebElement> hoverlist = driver.findElements(By.xpath("(//nav[@aria-label='Top Categories']/ul)[3]/li"));
		System.out.println(hoverlist.size());
		
		for(int i=0;i<hoverlist.size();i++)
		{
			System.out.println(hoverlist.get(i).getText());
		}
		
		/* for (WebElement a : hoverlist)
		 {
		    System.out.println(a.getText());
		  */
		 		
		
		
		
	

	}

}
