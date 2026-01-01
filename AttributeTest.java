package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AttributeTest {

	public static void main(String[] args) {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.ebay.ca/"); 
//Link<WebElement> hiddentext= driver.findElements(By.xpath("//input[@placeholder='Search for anything']"));
		String s = driver.findElement(By.id("gh-ac")).getAttribute("placeholder"); //Write selenium code which read and print
		//String actualtitle= driver.findElement(By.xpath("//input[@placeholder='Search for anything']")).getText();
		
	    System.out.println(s);
	   driver.findElement(By.id("gh-ac")).sendKeys("iphone");
	   String a =driver.findElement(By.id("gh-ac")).getAttribute("value");
	   System.out.println(a);
				
		
		
	
		
	}

}
