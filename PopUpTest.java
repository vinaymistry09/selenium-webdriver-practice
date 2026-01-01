package selenium;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class PopUpTest {

	//static WebDriver wd;
	public static void main(String[] args) {
		
	
		//System.setProperty("webdriver.chrome.driver","C:\\Selenium\\chromedriver_win32/chromedriver.exe");
		//ChromeOptions options = new ChromeOptions();
		//options.addArguments("--disable-notifications");
		
		//WebDriver driver=new ChromeDriver();
		WebDriver driver= new FirefoxDriver();
		
		driver.get("https://www.aliexpress.com/");
		List<WebElement> popup= driver.findElements(By.className("_24EHh"));
		System.out.println(popup.size());
		if( popup.size()>0)
		{
			popup.get(0).click();
		}
		driver.findElement(By.id("search-key")).sendKeys("Computer");
		
		//String mainwindow = driver.getWindowHandle();
		 //Set<String> childwindows=driver.getWindowHandles();
		 /*for(String handle : childwindows)
		 {
			 if(!handle.equals(mainwindow))
			 {
				 driver.switchTo().window(handle);
				 driver.close();	
				 //driver.quit();
			 } 			 
		 }*/
		/* driver.switchTo().window(mainwindow);
		 String s = driver.findElement(By.id("search-key")).getAttribute("placeholder");
			System.out.println(s);*/
			
	
			
			//String a= driver.findElement(By.id("search-key")).getAttribute("value");
			//System.out.println(a);*/
		

	}

}
