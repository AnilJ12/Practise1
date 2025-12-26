package AJ.AJ;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Using_Explicit_Wait {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	//Using the Explicit Wait
	//Creating the object of WebDriver Wait and Passing the driver and time as a argument.
		WebDriverWait w =new WebDriverWait(driver, Duration.ofSeconds(5));
		
		driver.get("http://www.rahulshettyacademy.com/seleniumPractise/");
		String[] vname = { "Pomegranate", "Grapes", "Banana", "Pumpkin"};
		
		addItems(driver, vname);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		//we got the error because, we are looking element is not coming up, it's taking the time.
		//so we are giving the Implicit Wait globally to get ride of the issue.
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Enter promo code']")));
		driver.findElement(By.cssSelector("input[placeholder='Enter promo code']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.className("promoBtn")).click();
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='promoInfo']")));
		System.out.println(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText());
		
		
		
	}
	
	
	static void addItems(WebDriver driver, String[] vname )
	{
		List<WebElement> itemname = driver.findElements(By.xpath("//h4[@class='product-name']"));
		int j = 0;
	//	Thread.sleep(3000);
		for (int i = 0; i < itemname.size(); i++) {
			j++;
			String productname = itemname.get(i).getText().split("-")[0].trim();
			List<String> rename = Arrays.asList(vname);
			if (rename.contains(productname)) {
				driver.findElements(By.xpath("//div[@class=\"product-action\"]/button")).get(i).click();
				if (j == vname.length) {
					break;
				}

			}

	}

}

}
