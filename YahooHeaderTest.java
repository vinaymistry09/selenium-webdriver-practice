package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class YahooHeaderTest {

	public static void main(String[] args) {
		
		//Homework
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://ca.yahoo.com/");  //will get size 24 /28   will get text different
		
	    List<WebElement> allyahooh= driver.findElements(By.xpath("//ul[@class='_yb_smhpw _yb_iww44']/li"));  // use role=presentation
	    
	    System.out.println(allyahooh.size());
	   
	    for (int i=0; i<allyahooh.size();i++)
	    {
	    	System.out.println(allyahooh.get(i).getText());
	    }
	    

	}

}
