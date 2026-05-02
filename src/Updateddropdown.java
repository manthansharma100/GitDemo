import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Updateddropdown {

	public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	driver.manage().window().maximize();
	
	//System.out.println(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
	Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
	driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).click();
	//System.out.println(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
	Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='friendsandfamily']")).isSelected());
	
	int a = driver.findElements(By.cssSelector("input[type='checkbox']")).size();
	System.out.println(a);
	
	driver.findElement(By.id("divpaxinfo")).click();
	System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	Thread.sleep(2000);
	int i = 1;
	while(i<5)
	{
		driver.findElement(By.id("hrefIncAdt")).click();
		i++;
	}
	
	driver.findElement(By.id("btnclosepaxoption")).click();
	//System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(),"5 Adult");
	}

}
