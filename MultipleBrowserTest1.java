package selenium;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class MultipleBrowserTest1 {

	public static void main(String[] args) {
		//reaf from excel 
		 Xls_Reader d= new Xls_Reader("C:\\Qa\\Testing/NikulTest.xlsx");
		 
//String browser = "browser";
String browser=d.getCellData("Data1", "Browser", 2);
System.out.println(browser);
//String abc= prop.getProperty("browser");
WebDriver driver;
if (browser.equals("Firefox"))
{
driver = new FirefoxDriver();
}
else if( browser.equals("Chrome"))
{
	 driver= new ChromeDriver();
}
else
{
 driver=new SafariDriver();
}
		
		//ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.findElement(By.id("email")).sendKeys("vinaymis@gjvo"); // wrong email id
		driver.findElement(By.id("pass")).sendKeys("jjdjdjj"); //wromg password
		driver.findElement(By.name("login")).click();
		
	}



	}


