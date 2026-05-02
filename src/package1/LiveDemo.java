package package1;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LiveDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");

		// click on the column
		driver.findElement(By.xpath("//tr/th[1]")).click();

		// capture all webElements into list
		List<WebElement> itemsList = driver.findElements(By.xpath("//tr/td[1]"));

		// capture text of all webElements into new(original) list (using streams)
		List<String> originalList = itemsList.stream().map(s -> s.getText()).collect(Collectors.toList());

		// apply sort on the list obtained from step 3-->sorted list
		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());

		// compare original list vs sorted list
		Assert.assertTrue(originalList.equals(sortedList));

		// scan the name column with get text and print the price when you reach Beans

		// List<String> price =
		// itemsList.stream().filter(s->s.getText().contains("Rice")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
		// price.forEach(a->System.out.println(a));
		/*
		 * the problem with this(above 2 lines) code is that the item that we are
		 * searching for should be present on the first page of the website only then it
		 * will work but if the item is not present on the first page the we have to
		 * apply pagination concept for example here now we want to get the price of
		 * rice which is present on the 4th page so for that we have to add the
		 * following code in this to get the price of rice after moving to the 4th page
		 */

		List<String> price;
		do {
			List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));

			price = rows.stream().filter(s -> s.getText().contains("Rice")).map(s -> getPriceVeggie(s))
					.collect(Collectors.toList());
			price.forEach(a -> System.out.println(a));

			if (price.size() < 1) {
				driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
			}

		} while (price.size() < 1);

	}

	public static String getPriceVeggie(WebElement s) {
		String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return priceValue;
	}
}
