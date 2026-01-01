package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CssSelectorClassTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.cssSelector("#email")).sendKeys("abc123.com");
	    
	    driver.findElement(By.cssSelector("#pass")).sendKeys("hbbjhbjbjbjbjb");
	    
		
		driver.findElement(By.cssSelector("*[data-testid='royal_login_button']")).click();
	 
	}

}
