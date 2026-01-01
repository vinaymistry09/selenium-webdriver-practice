package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class AmazonHoverTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	//Homework
	
	//sign inhover 
		//list size 
		
	FirefoxDriver driver= new FirefoxDriver();
	driver.get("https://www.amazon.ca/?tag=hydcaabkg-20&hvadid=317545724573&hvpos=&hvnetw=g&hvrand=7615213023086980591&hvpone=&hvptwo=&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9000121&hvtargid=kwd-331763788234&ref=pd_sl_98shnmqvln_e&hydadcr=20063_10818767");
	//Thread.sleep(1000);
	
	WebElement Amazonhover = driver.findElement(By.xpath("//a[@id='nav-link-accountList']//span"));
			
	
	Actions builder= new Actions(driver);
	builder.moveToElement(Amazonhover).build().perform();
	Thread.sleep(1000);
	
	List <WebElement> hovertext = driver.findElements(By.xpath("//div[@id='nav-al-wishlist']//a"));
	
	System.out.println(hovertext.size());
	
	for (WebElement a: hovertext)
	{
		System.out.println(a.getText());
	}
	
	
	}
	
	
	}
	

