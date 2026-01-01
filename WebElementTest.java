package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebElementTest {

	public static void main(String[] args) {
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		
		 WebElement email= driver.findElement(By.id("email")); // wrong email id
		 email.sendKeys("djsnmfkfmkdmfkdmfm");
		 
		 WebElement password= driver.findElement(By.id("pass"));//wromg password
		 password.sendKeys("jjdjdjj");
		 
		 WebElement login = driver.findElement(By.name("login"));
		 login.click();
		
		
		
		

	}

}
