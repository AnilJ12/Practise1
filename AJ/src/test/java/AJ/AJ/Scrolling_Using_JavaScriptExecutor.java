package AJ.AJ;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class Scrolling_Using_JavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
	//	System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor)driver;
	//Scrolling the Webpage.
		js.executeScript("window.scrollBy(0,500)");;
		Thread.sleep(2000);
	//Scrolling the table/component within the window browser. using the DOM Object
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		List<WebElement> value = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum=0;
		for (int i=0; i<value.size(); i++) 
		{
			sum = sum +Integer.parseInt(value.get(i).getText());
		}
		
		System.out.println(sum);
		String total = driver.findElement(By.className("totalAmount")).getText();
		System.out.println(total);
		int amt =Integer.parseInt(total.split(":")[1].trim());
		Assert.assertEquals(sum, amt);
		System.out.println(amt);
		
		driver.quit();
		
	}

}
