package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.firefox.FirefoxDriver;

public class KeysTest {

	public static void main(String[] args) throws InterruptedException {
	
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://auth.scotiaonline.scotiabank.com/online?oauth_key=mg-WYxAwSrs&oauth_key_signature=eyJraWQiOiJrUFVqdlNhT25GWUVDakpjMmV1MXJvNGxnb2VFeXJJb2tCbU1oX3BiZXNVIiwidHlwIjoiSldUIiwiYWxnIjoiUlMyNTYifQ.eyJyZWZlcmVyIjoiaHR0cHM6XC9cL3d3dy5zY290aWFiYW5rLmNvbVwvIiwib2F1dGhfa2V5IjoibWctV1l4QXdTcnMiLCJjb25zZW50X3JlcXVpcmVkIjpmYWxzZSwicmVkaXJlY3RfdXJpIjoiaHR0cHM6XC9cL3d3dy5zY290aWFvbmxpbmUuc2NvdGlhYmFuay5jb21cL29ubGluZVwvbGFuZGluZ1wvb2F1dGhsYW5kaW5nLmJucyIsImV4cCI6MTY4MTA3MTM3NywiaWF0IjoxNjgxMDcwMTc3LCJqdGkiOiI2OThjZmMzNC1kYThlLTQ4NmEtYjI1MC1hYTM0YmU0ZjdhMWEiLCJjbGllbnRfaWQiOiI4ZWU5MGMzOS0xYzUyLTRmZjQtOGFlNi1hN2I1NGM1Mzk5MzMiLCJjbGllbnRfbWV0YWRhdGEiOnsiQ2hhbm5lbElEIjoiU09MIiwiQXBwbGljYXRpb25Db2RlIjoiSDcifSwiaXNzdWVyIjoiaHR0cHM6XC9cL3Bhc3Nwb3J0LnNjb3RpYWJhbmsuY29tIn0.dlbaoe3E69JByTspQz4hWr-6Wzp2xMtciLfw6ttprgLzUlFtbbGc6XXI_QTgGFC-jRCbd1kSjc8r7XaamGh0VINnfwPpvwWjbn-FQj7h66EP70nrBcNbfxDnetFP0ofZ_xuptspG-xi9TiVIxv8qVYLsYPVN74_1Czc8V6R0aliVQS6fnuwSuJdlrgnkvDrBC9PqK-AS4iqS314KnuJdLRd-Ha3emtrqNYneuHnj6kaCp_HMIShQPReauyOVpmUNNj_DNavqaha1vmjgVgqBNDWl65W3mC0MWsxuaJT3MJcGAtclPyaybys5XXC5MdjxZfRCHsB7PPXKnVhtNlEkpA&preferred_environment=");
		  //enter wrong email id  with special char 
		driver.findElement(By.id("usernameInput-input")).sendKeys("ndndjdjj#$");
		
		
		//enter wrong password
		driver.findElement(By.id("password-input")).sendKeys("njnjfnjn");
		//driver.findElement(By.id("password-input")).sendKeys("njnjfnjn"+ Keys.ENTER);
		driver.findElement(By.id("password-input")).sendKeys(Keys.ENTER);
		//click on sign in button
		//driver.findElement(By.id("signIn")).click();
		
		Thread.sleep(2000);
		
		String expectedErr= "Please enter a username or card number without special characters.";
		String actualErr = driver.findElement(By.id("UsernameTextField__errors-usernameInput")).getText();
		System.out.println(actualErr);
		if(expectedErr.equals(actualErr))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("fail");
		}
	}

}
