package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonHeaderTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.amazon.ca/");  //will get size 24 /28   will get text different
		Thread.sleep(4000);
		WebElement Amazonhover = driver.findElement(By.xpath("//a[@id='nav-link-accountList']//span"));
		
		
		Actions builder= new Actions(driver);
		builder.moveToElement(Amazonhover).build().perform();
		Thread.sleep(1000);
		
	    List<WebElement> allamazonh= driver.findElements(By.xpath("//div[@id='nav-xshop']/a"));
	    
	    System.out.println(allamazonh.size());
	   
	    for (int i=0; i<allamazonh.size();i++)
	    {
	    	System.out.println(allamazonh.get(i).getText());
	    }
	    
	    

	}

}
