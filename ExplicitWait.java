package selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {

	public static void main(String[] args) throws InterruptedException {
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://echoecho.com/javascript4.htm");
		//Thread.sleep(3000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//input[@name='B2']")).click();
		//Thread.sleep(2000);
		wait.until(ExpectedConditions.alertIsPresent());   //interview Question .alertIsPresnt types of 
		Alert al=driver.switchTo().alert();
		System.out.println(al.getText());
		al.accept();		
	    //al.dismiss();
		
		


	}

}
