package package1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("(//a[@class='blinkingText'])[1]")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentid = it.next();
		String childid = it.next();
		driver.switchTo().window(childid);
		
		String username = driver.findElement(By.cssSelector("p.im-para.red")).getText().split("with")[0].split("at")[1].trim();	
		
		driver.switchTo().window(parentid);
		
		driver.findElement(By.id("username")).sendKeys(username);
		
		
	}

}
