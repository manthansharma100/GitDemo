package package1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InterviewQuestions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		//driver.get("https://pagespeed.web.dev/");
		//driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//driver.findElement(By.cssSelector("input.VfPpkd-fmcmS-wGMbrd")).sendKeys("https://www.amazon.com/");
		//driver.findElement(By.xpath("//span[text()='Analyze']")).click();
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".lh-exp-gauge__percentage")));
		//System.out.println(driver.findElement(By.cssSelector(".lh-exp-gauge__percentage")).getText());
        // xpath for svg or g tag elements = //*[name()='text' and @class='lh-exp-gauge__percentage']
		
		driver.get("https://www.makemytrip.com/flights/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("fromCity")).click();
		driver.findElement(By.xpath("//input[@aria-autocomplete='list']")).sendKeys("Pune");
		driver.findElement(By.cssSelector(".revampedSearchSuggestionMain")).click();
		driver.findElement(By.id("toCity")).click();
		driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("Kolkata");
		driver.findElement(By.xpath("//span[text()='Kolkata, India']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[@class='DayPicker-Day']/div/p[text()='29'])[1]")).click();
		
	}

}
