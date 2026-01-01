package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ElementPresentTest {

	public static void main(String[] args) {
		// we can verify element presnt or not using webelement web element must be present 
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.google.com/");
		driver.findElement(By.linkText("About")).click();
		
		/*if (driver.findElement(By.linkText("About")).isDisplayed()) {
			System.out.println("Element Present");
		}
		else
		{
			System.out.println("Element not Present");
		}*/
       List<WebElement> element = driver.findElements(By.linkText("jkndjfnjdnj"));
       System.out.println(element.size());
       
       if(element.size()>0)
       {
    	   System.out.println("Element Present");
       }
       else
       {
    	   System.out.println("Element Not Present");
       }
	}

}
