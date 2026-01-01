package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.print.PrintOptions;
import org.openqa.selenium.support.ui.Select;

public class DropDownTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.ebay.ca/");
		Thread.sleep(10000);
       List<WebElement> alloptions = driver.findElements(By.xpath("//select[@id='gh-cat']/option")); 
		
		
		System.out.println(alloptions.size());
		for(int i=0; i<alloptions.size();i++)
		{
			if(alloptions.get(i).isSelected())
			System.out.println(alloptions.get(i).getText()+"------------"+ alloptions.get(i).isSelected());
			 
			/*if (alloptions.get(i).isSelected()==true)
			{ 
				System.out.println(alloptions.get(i).getText());
			}
			else
			{
			System.out.println("Fail");
			}*/
		}
		WebElement box= driver.findElement(By.id("gh-cat"));
		Select s = new Select(box);
		
		s.selectByIndex(2); //Art 
	    Thread.sleep(2000);
	   
	    s.selectByValue("2984");
		Thread.sleep(2000);
	    
		s.selectByVisibleText("Books");
		Thread.sleep(2000);
		System.out.println("---------------After Selections----------------");
		
		for(int i=0; i<alloptions.size();i++)
		{
			if(alloptions.get(i).isSelected())
			System.out.println(alloptions.get(i).getText()+"------------"+ alloptions.get(i).isSelected());
			 
	
	
			//print only if it is selected
		}
		
	}

}
