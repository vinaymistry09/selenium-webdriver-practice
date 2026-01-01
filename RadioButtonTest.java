package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RadioButtonTest {

	public static void main(String[] args) throws InterruptedException {
	

		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		Thread.sleep(3000);
		
	/*	String s= driver.findElement(By.xpath("//input[@name='group1']")).getAttribute("value");
		List<WebElement> all=driver.findElements(By.xpath("//input[@name='group1']"));
		System.out.println(all.size());
		
		System.out.println(s);
		for(int i=0; i<all.size();i++)
		{
			System.out.println(all.get(i).getText());
		}*/
		List<WebElement> all=driver.findElements(By.name("group1"));
		System.out.println(all.size());
		for(int i=0; i<all.size();i++)
		{
			System.out.println(all.get(i).getAttribute("value")+"----------"+all.get(i).isSelected());
		}
		
		//driver.findElement(By.xpath("//input[@value='Cheese']")).click();
		all.get(2).click();
		
		System.out.println("-------After Clicking on Cheese-------------");
		for(int i=0; i<all.size();i++)
		{
			System.out.println(all.get(i).getAttribute("value")+"----------"+all.get(i).isSelected());
		}
		
		
		
	}

}
