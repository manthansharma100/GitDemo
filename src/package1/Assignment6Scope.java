package package1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6Scope {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.findElement(By.id("checkBoxOption2")).click();
		String a = driver.findElement(By.cssSelector("label[for='benz']")).getText();
		System.out.println(a);

		WebElement stdr = driver.findElement(By.id("dropdown-class-example"));
		Select dropdown = new Select(stdr);
		List<WebElement> options = dropdown.getOptions();
		for (int i = 0; i < options.size(); i++) {
			String c = options.get(i).getText();
			if (c.equals(a)) {
				dropdown.selectByIndex(i);
			}
		}
		driver.findElement(By.id("name")).sendKeys(a);

		driver.findElement(By.id("alertbtn")).click();

		String text = driver.switchTo().alert().getText();

		if (text.contains(a)) {
			System.out.println(text);
			driver.switchTo().alert().accept();
		}

	}

}
