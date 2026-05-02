import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment2UI {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.manage().window().maximize();
		driver.findElement(By.name("name")).sendKeys("Manthan Sharma");
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("email");
		driver.findElement(By.cssSelector("#exampleInputPassword1")).sendKeys("password");
		Thread.sleep(2000);
		driver.findElement(By.id("exampleCheck1")).click();
		WebElement stdr = driver.findElement(By.id("exampleFormControlSelect1"));
		Select dropdown = new Select(stdr);
		dropdown.selectByIndex(0);
		System.out.println(dropdown.getFirstSelectedOption().getText());
		Thread.sleep(2000);
		driver.findElement(By.id("inlineRadio1")).click();
		Thread.sleep(2000);
		driver.findElement(By.name("bday")).sendKeys("15-06-1998");
		Thread.sleep(2000);
		driver.findElement(By.cssSelector(".btn.btn-success")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());

	}

}
