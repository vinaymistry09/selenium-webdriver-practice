package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.JavascriptExecutor;
public class JavaScriptScrollExecutorclassTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
// USed to scroll our scrollbar
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.ebay.ca/");
	//	Thread.sleep(3000);
		WebElement Registration=driver.findElement(By.linkText("Registration"));
		//Registration.click();
			
		JavascriptExecutor jse=(JavascriptExecutor)driver;
	//	System.out.println(Registration.getLocation());
	//	jse.executeScript("window.scrollBy(0,2200)");
		
		//option 2 - Scroll until the element is in the view
			//	jse.executeScript("arguments[0].scrollIntoView(true);", Registration);
				
				//option 3 - Direct click using Java Script Executor class
				jse.executeScript("arguments[0].click()", Registration);
		
		
	}

}
