package selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MultipleWindowTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub


		
		//Interview	set doesn't have the index thats why we use iterator
		//allindow.iterator();
		
	
			FirefoxDriver driver = new FirefoxDriver();
			driver.get("https://accounts.google.com/InteractiveLogin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&emr=1&followup=https%3A%2F%2Fmail.google.com%2Fmail%2Fu%2F0%2F&osid=1&passive=1209600&service=mail&ifkv=Af_xneE6YFrW-V8afpb6ShxsScuz9mPsxiaAI_ZDnrIP3tqJ3LbWy8U9hyIxW4yZCTgFfDzq2Jrs&flowName=GlifWebSignIn&flowEntry=ServiceLogin");
			
			
			driver.findElement(By.linkText("Help")).click();
			Thread.sleep(6000);
			
			Set<String> allWindows = driver.getWindowHandles();
			System.out.println(allWindows.size());
			
			Iterator <String> iter = allWindows.iterator();
			String parentWindow = iter.next();
			String childWindow= iter.next();
			System.out.println(parentWindow);
			System.out.println(childWindow);
			
			driver.switchTo().window(childWindow);
			
			System.out.println(driver.getTitle());
			
			driver.close();
			
			driver.switchTo().window(parentWindow);
			System.out.println(driver.getTitle());
			
			
			
		}

	
	}


