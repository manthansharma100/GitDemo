package package1;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3Explicitwait {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		int j = 0;
		String username = getPassword(driver);
		String[] items = {"iphone","Samsung","Nokia","Blackberry"};
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys("Learning@830$3mK2");
		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
	    driver.findElement(By.id("okayBtn")).click();
	    WebElement stdr = driver.findElement(By.cssSelector("select.form-control"));
	    Select dropdown = new Select(stdr);
	    dropdown.selectByIndex(2);
	    driver.findElement(By.id("terms")).click();
	    driver.findElement(By.id("signInBtn")).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a.nav-link.btn.btn-primary")));
	    
	   List<WebElement> products = driver.findElements(By.cssSelector("h4.card-title"));
	    
	   for(int i=0; i<products.size(); i++)
	   {
		   List<String> phones = Arrays.asList(items);
		   String[] cells = products.get(i).getText().split(" ");
		   String cellphones = cells[0].trim();
		   
		   if(phones.contains(cellphones))
		   {
			   j++; 
			   
			   driver.findElements(By.cssSelector("button.btn.btn-info")).get(i).click();
			   
			   if(j==items.length)
			   {
				   break;
			   }
		   }
	   }
	   
	    driver.findElement(By.cssSelector("a.nav-link.btn.btn-primary")).click();
	    
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[@class='navbar-brand'])[2]")));
	    System.out.println(driver.findElement(By.xpath("(//a[@class='navbar-brand'])[2]")).getText());
		

	}
	
	public static String getPassword(WebDriver driver)
	{
		String a = driver.findElement(By.cssSelector("p.text-center.text-white")).getText();
		String[] b = a.split("and");
		String[] c = b[0].split("is");
		String usnm = c[1].trim();
		return usnm;
		
	}

}
