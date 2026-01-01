package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import com.google.common.base.Verify;

public class DragAndDropTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FirefoxDriver driver= new FirefoxDriver();
	    driver.get("https://jqueryui.com/droppable/");
	driver.switchTo().frame(0);
	
	 WebElement element = driver.findElement(By.id("droppable"));
	   
	     WebElement element1 = driver.findElement(By.id("draggable"));
	     
	     Actions builder=new Actions(driver);
	     builder.dragAndDrop(element1, element).build().perform();
	     
	  System.out.println(element1.getText());
	  if ( element1.getText().equals("Dropped"))
	  {
		  System.out.println("Test Pass");
	  }
	  else
	  {
		  System.out.println("Test Fail");
		  
	  }
	  
	     
	       
	}

}
