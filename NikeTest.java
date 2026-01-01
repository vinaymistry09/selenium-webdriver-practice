package selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class NikeTest {

	public static void main(String[] args) throws InterruptedException {
		
		//https://www.nike.com/ca/
		//hover on men and get size and text for the second column --shoees
		
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.nike.com/ca/");
		
    WebElement Men=	driver.findElement(By.linkText("Men"));
		
		Actions builder = new Actions(driver);
		builder.moveToElement(Men).build().perform();
		
		Thread.sleep(1000);
		
	List<WebElement> shoes =driver.findElements(By.xpath("//a[contains(@aria-label,'main-menu, Men, Shoes')]"));
		//  //a[contains(@aria-label,'main-menu, Men, Shoes')]   another Xpath using contain
		System.out.println(shoes.size());
		
		for(WebElement s:shoes)
		{
			System.out.println(s.getText());
		}

	}

}
