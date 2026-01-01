package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FacebookLoginTest {

	public static void main(String[] args) {
		
		FirefoxDriver driver= new FirefoxDriver();
		driver.get("https://www.facebook.com/");
		//1 can not use class name directly with space
		//driver.findElement(By.className("inputtext _55r1 _6luy")).sendKeys("njdnjdnnj");

		//2
		//driver.findElement(By.cssSelector(null)); // need to learn syntax for CSS Selector
		
		//3 id is working
		//driver.findElement(By.id("email")).sendKeys("nnfjdfndjnjdd");
		
		//4 linktext not working only for link text 
		//driver.findElement(By.linkText(null))
		
		//5 name working
		//driver.findElement(By.name("email")).sendKeys("jdnjfnnj");
		
		//6 partialLinkText not use - not working only for links
	     //driver.findElement(By.partialLinkText(null))

		//7  not unique not working
		//driver.findElement(By.tagName("input")).sendKeys("jkndfjdjfdjf");
	
	    //8 need to learn syntax for CSS
		//driver.findElement(By.xpath(null))
		
		//password 
		driver.findElement(By.name("pass")).sendKeys("ndjnjd");
		
		// Login Button
		driver.findElement(By.tagName("button")).click();
		
		
	}

}
