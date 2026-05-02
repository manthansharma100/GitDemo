package package1;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class BrokenLinks {

    public static void main(String[] args) throws MalformedURLException, IOException, URISyntaxException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		SoftAssert a = new SoftAssert();
		
		//broken url
		//Step-1 is to get url's tied up to the links using selenium
		//Step-2 Java methods will those url's and get you the status codes
		//if status code>400 then url is not working-->link which is tied to that url is broken
		
		//String url = driver.findElement(By.cssSelector("a[href*=brokenlink]")).getAttribute("href");
		
		List<WebElement> links = driver.findElements(By.cssSelector(".gf-li a"));
		
		for(WebElement link : links) 
		{
			String url = link.getAttribute("href");
			
			HttpURLConnection conn = (HttpURLConnection)new URI(url).toURL().openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			int respCode = conn.getResponseCode();
			System.out.println(respCode);
			/*if(respCode>400)
			{
				System.out.println("The link with text "+link.getText()+" is broken with response code "+ respCode);
				Assert.assertTrue(false);
			}*/
			
			//We can use softassert also to continue checking the links and also we can skip if condition also using this assert
			
			a.assertTrue(respCode<400, "The link with text "+link.getText()+" is broken with response code "+ respCode);
		}
		
		a.assertAll();
    }
}
