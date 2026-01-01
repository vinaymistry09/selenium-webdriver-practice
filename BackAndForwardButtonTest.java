package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BackAndForwardButtonTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.google.com/");
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		//wait.until(ExpectedConditions.elementToBeClickable(By.linkText("About")));	
		driver.findElement(By.linkText("About")).click();
		//Thread.sleep(3000);
		wait.until(ExpectedConditions.titleIs("About Google, Our Culture & Company News"));
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		//Thread.sleep(3000);
		wait.until(ExpectedConditions.titleIs("Google"));
		System.out.println(driver.getTitle());
		
		driver.navigate().forward();
		//Thread.sleep(3000);
		wait.until(ExpectedConditions.titleIs("About Google, Our Culture & Company News"));
		System.out.println(driver.getTitle());
		
	//	wait.until(ExpectedConditions.alertIsPresent()); 
		

	}

}
