package package1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Scope {

	public static void main(String[] args) throws InterruptedException {
		
     	WebDriver driver = new ChromeDriver();
     	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
     	System.out.println(driver.findElements(By.tagName("a")).size());//-->1.) to get the count of links on the entire webpage
     	
     	//2.) count the number of links present in the footer section only
     	WebElement footerdriver = driver.findElement(By.id("gf-BIG"));//-->limiting the webdriver scope to the footer section only
     	
     	System.out.println(footerdriver.findElements(By.tagName("a")).size());
     	
     	//3.) count the number of links in the first column of the footer section
     	WebElement columndriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
     	
     	System.out.println(columndriver.findElements(By.tagName("a")).size());
     	
     	//4.) click on each link present in the first column and check whether the link is working or not
     	
         int x = columndriver.findElements(By.tagName("a")).size();
         for(int i = 1; i<x ; i++)
         {
        	String clickontab =  Keys.chord(Keys.CONTROL,Keys.ENTER);
        	
        	columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickontab);
        	Thread.sleep(5000);
         }
        	
        	Set<String> windows = driver.getWindowHandles();
        	Iterator<String> it = windows.iterator();
        
        	while(it.hasNext())
        	{
        		driver.switchTo().window(it.next());
        		System.out.println(driver.getTitle());
        	}
       }

}
