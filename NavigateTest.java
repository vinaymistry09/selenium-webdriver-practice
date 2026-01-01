package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateTest {

	public static void main(String[] args) {
	
		FirefoxDriver driver= new FirefoxDriver();
		//driver.get("https://www.facebook.com/");
		driver.navigate().to("https://www.facebook.com/");
		driver.manage().window().minimize();

		driver.findElement(By.id("email")).sendKeys("vinaymis@gjvo"); // wrong email id
		driver.findElement(By.id("pass")).sendKeys("jjdjdjj"); //wromg password
		driver.findElement(By.name("login")).click();
	}

}
 /* difference beteen  - driver.get  - take ebay.ca// 
  driver.naviget.to  interview question*/