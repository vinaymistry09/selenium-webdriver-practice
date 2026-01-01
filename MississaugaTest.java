package selenium;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
public class MississaugaTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.mississauga.ca/");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//button[contains(text(),'Our organization')]")).click();
		
		//List<WebElement> mississauga= driver.findElements(By.xpath("//ul[@class='dropdown-menu nav-dropdown-menu show']/li"));
		
		List<WebElement> mississauga= driver.findElements(By.xpath("//ul[@class='main-nav-links']/li[3]//li"));
		

		System.out.println(mississauga.size());
		
		for(WebElement a : mississauga)
		{
			System.out.println(a.getText());
		
		//https://www.mississauga.ca/ 
	}
	}
}
