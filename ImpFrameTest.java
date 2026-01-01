package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ImpFrameTest {

	public static void main(String[] args) {
		
		
		
			FirefoxDriver driver= new FirefoxDriver();
		    driver.get("https://jqueryui.com/droppable/");
		
		//write a code that link is present or not
		    List<WebElement> element = driver.findElements(By.linkText("Sortable"));
		       System.out.println(element.size());
		       
		       if(element.size()>0)
		       {
		    	   System.out.println("Element Present");
		       }
		       else
		       {
		    	   System.out.println("Element Not Present");
		       }
	   //verify box presnet or not
		       List<WebElement> element1 = driver.findElements(By.id("draggable"));
		       System.out.println(element1.size());
		       
		       if(element1.size()>0)
		       {
		    	   System.out.println("Draggable Element Present");
		       }
		       else
		       {
		    	   System.out.println("Draggable Element Not Present");
		       }
		
		       //driver.switchTo().frame(0); //by Index
		      // driver.switchTo().frame(null); // By string and in string , needs to pass either id or name in this case we ont have id /name
		       driver.switchTo().frame(driver.findElement(By.className("demo-frame")));  // webelement
		       System.out.println("-----------------After switch to fame-----------------");
		      element = driver.findElements(By.linkText("Sortable"));
		       System.out.println(element.size());
		       
		       if(element.size()>0)
		       {
		    	   System.out.println("Element Present");
		       }
		       else
		       {
		    	   System.out.println("Element Not Present");
		       }
	   //verify box presnet or not
		       element1 = driver.findElements(By.id("draggable"));
		       System.out.println(element1.size());
		       
		       if(element1.size()>0)
		       {
		    	   System.out.println("Draggable Element Present");
		       }
		       else
		       {
		    	   System.out.println("Draggable Element Not Present");
		       }
		       System.out.println("------------------------------- Switching back to main page--------------");
		       driver.switchTo().defaultContent();
		       element = driver.findElements(By.linkText("Sortable"));
		       System.out.println(element.size());
		       
		       if(element.size()>0)
		       {
		    	   System.out.println("Element Present");
		       }
		       else
		       {
		    	   System.out.println("Element Not Present");
		       }
	   //verify box presnet or not
		       element1 = driver.findElements(By.id("draggable"));
		       System.out.println(element1.size());
		       
		       if(element1.size()>0)
		       {
		    	   System.out.println("Draggable Element Present");
		       }
		       else
		       {
		    	   System.out.println("Draggable Element Not Present");
		       }
	}
	

}
