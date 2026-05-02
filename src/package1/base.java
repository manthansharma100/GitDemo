package package1;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class base {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));--->implicit wait is not working here so i have added explicit wait in line 
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));// number 31 and 37 so that it runs properly without any error. This is the
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");   //  new method of implicit wait so it might be unstable therefore not working.

		driver.manage().window().maximize();                              
		String[] itemsNeeded = { "Brocolli", "Cucumber", "Beetroot" };

		addItems(driver, itemsNeeded);
		
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='text']")));
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("rahulshettyacademy");
		
		driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));
		System.out.println(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());

	}

	public static void addItems(WebDriver driver, String[] itemsNeeded) {

		int j = 0;

		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		// Thread.sleep(2000);

		for (int i = 0; i < products.size(); i++) {

			String[] name = products.get(i).getText().split("-");
			String formattedName = name[0].trim();

			List ItemsNeededList = Arrays.asList(itemsNeeded);

			if (ItemsNeededList.contains(formattedName)) {
				// click on add to cart
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
                j++;
				if (j == itemsNeeded.length) {
					break;
				}
			}

		}
	}
}
