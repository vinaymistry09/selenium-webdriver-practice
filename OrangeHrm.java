package selenium;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class OrangeHrm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	FirefoxDriver driver=new FirefoxDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
    driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
    
	}

}
