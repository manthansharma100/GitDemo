package package1;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Lecture127NewWindow {

	public static void main(String[] args) throws InterruptedException, IOException  {
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		//invoking new window or tab using selenium
		//driver.switchTo().newWindow(WindowType.TAB);
		driver.switchTo().newWindow(WindowType.WINDOW);
		
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentWindow = it.next();
		String childWindow = it.next(); 
		driver.switchTo().window(childWindow);
		driver.get("https://rahulshettyacademy.com/");
		
		String  coursename = driver.findElements(By.cssSelector("h3")).get(1).getText();
		
		driver.switchTo().window(parentWindow);
		Thread.sleep(3000);
		
		WebElement name = driver.findElement(By.cssSelector("[name='name']"));
		name.sendKeys(coursename);
		//Getting screenshot of a particular webelement
		File file = name.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("logo.png"));
		//driver.quit();
		
		//getting height and width of a particular webelement
		//System.out.println(name.getRect().getDimension().getHeight());
		//System.out.println(name.getRect().getDimension().getWidth());
		
		System.out.println(name.getRect().getHeight());
		System.out.println(name.getRect().getWidth());
		
	}

}
