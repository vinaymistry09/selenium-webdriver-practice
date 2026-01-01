package selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class ImplicitWaitTest {

	public static void main(String[] args) throws InterruptedException {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); 
		//click on create a new account button
		driver.findElement(By.linkText("Create new account")).click();
		Thread.sleep(4000);
		
		//Enter last name
		driver.findElement(By.name("lastname")).sendKeys("xyzz");
		driver.findElement(By.name("reg_email__")).sendKeys("9999999999");
		driver.findElement(By.id("password_step_input")).sendKeys("123456");
		
		driver.findElement(By.name("websubmit")).click();
		// select month July , date select 10, year 2000 click on the radio button male or female  do everything except firstname
		WebElement fbdropdown= driver.findElement(By.id("day"));
	    Select s= new Select(fbdropdown);
	    
	    s.selectByValue("10");
	    Thread.sleep(2000);
	    
	    WebElement fbdropdown1= driver.findElement(By.id("month"));
	    Select s1= new Select(fbdropdown1);	    
	    s1.selectByValue("7");
	    Thread.sleep(2000);
	   	    
	    
	    WebElement fbdropdown2= driver.findElement(By.id("year"));
	    Select s2= new Select(fbdropdown2);	    
	    s2.selectByValue("2000");
	    Thread.sleep(2000);
	    
	    List<WebElement> gender= driver.findElements(By.name("sex"));
	   //List<WebElement> gender= driver.findElements(By.className("mtm _5wa2 _5dbb"));
	    
	    System.out.println(gender.size());
	    
	    for(int i=0; i<gender.size();i++)
	    {
	    	gender.get(1).click();
	    	if(gender.get(i).isSelected())
	    	System.out.println(gender.get(i).getAttribute("value")+"--------"+gender.get(i).isSelected());
	    	//System.out.println(gender.get(i).getText()+"--------"+gender.get(i).isSelected());
	  
	    }
		//enter 10 digit mobile number
		//enter any wrong password
		
		
		
		//click on sign up
		
		
		
	}
		
	}


