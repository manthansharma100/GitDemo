package package1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment8Autosuggestive {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		Actions a = new Actions(driver);
		
		a.moveToElement(driver.findElement(By.id("autocomplete"))).click().sendKeys("uni").build().perform();
		Thread.sleep(2000);
		
		List<WebElement> countries = driver.findElements(By.cssSelector("li[class='ui-menu-item']"));
		for(int i =0; i<countries.size(); i++)
		{
			String c = countries.get(i).getText();
			
			if(c.contains("United States"))
			{
				a.moveToElement(countries.get(i)).click().build().perform();
				break;
			}
		}
     }

}
