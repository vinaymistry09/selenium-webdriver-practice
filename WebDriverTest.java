package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverTest {

	public static void main(String[] args) {
		// Parentclass(InterfaceName) Objname = new ClassName();
		WebDriver driver = new FirefoxDriver();
		
		//FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("vinaymis@gjvo"); // wrong email id
		driver.findElement(By.id("pass")).sendKeys("jjdjdjj"); //wromg password
		driver.findElement(By.name("login")).click();
		
	}

}
