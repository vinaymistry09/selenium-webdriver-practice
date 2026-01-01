package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ChromDriverTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Selenium\\chromedriver_win32/chromedriver.exe");
		//ChromeOptions options = new ChromeOptions();
		WebDriver driver=new ChromeDriver();
		//options.addArguments("--remote-allow-origins=*");
		//ChromeDriver driver=new ChromeDriver();
		
        driver.get("https://facebook.com/");
		driver.findElement(By.id("email")).sendKeys("vinaymis@gjvo"); // wrong email id
		driver.findElement(By.id("pass")).sendKeys("jjdjdjj"); //wrong password
		driver.findElement(By.name("login")).click();
		
	}

}
