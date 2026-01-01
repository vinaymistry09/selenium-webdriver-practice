package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class GmailLoginTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://accounts.google.com/v3/signin/identifier?dsh=S-737312200%3A1681591870074944&continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=AQMjQ7RiEfg9Q4z6lMfaFU8Ut91M0BhcHfrE8JY2kQNv5WFwD-Yn3AoXibyL7P3gBoEO2jY_1wSf&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin");
		
		
		//enter wrong email id
		driver.findElement(By.xpath("//input[@id='identifierId']")).sendKeys("kjsnfnfkfnkdfnmdkkdfm");
		//driver.findElement(By.xpath("//div[@class='VfPpkd-RLmnJb']")).click();
		driver.findElement(By.xpath("//span[contains(text(),'Next')]")).click();
		// click on next button
		
		Thread.sleep(4000);
		String expectedErr = "Couldn’t find your Google Account";
		
		String actualErr = driver.findElement(By.xpath("//div[@class='o6cuMc Jj6Lae']")).getText();
		
		System.out.println(actualErr);
		if(expectedErr.equals(actualErr))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("fail");
		}
		//verify actualErr and Expected Err
		
		

	}

}
