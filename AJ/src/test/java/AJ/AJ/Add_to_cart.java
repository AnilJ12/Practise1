package AJ.AJ;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Add_to_cart {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		driver.get("http://www.rahulshettyacademy.com/seleniumPractise/");
		// driver.manage().window().maximize();
		String[] vname = { "Cucumber", "Brocolli", "Pomegranate", "Grapes", "Banana", "Pumpkin", "Potato" };

		List<WebElement> itemname = driver.findElements(By.xpath("//h4[@class='product-name']"));
		int j = 0;
		Thread.sleep(3000);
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

		//Another way used for loop - Enhanced for loop.
		/*
		 * String[] name = { "Brocolli", "Beetroot", "Cucumber", "Grapes", "Onion" };
		int j = 0;
		List<WebElement> itemsname = driver.findElements(By.xpath("//div/h4[@class='product-name']"));
		Thread.sleep(2000);
		for (WebElement itemname : itemsname) {
			List itemsrequired = Arrays.asList(name);
			String itemnames = itemname.getText().split("-")[0].trim();
			if (itemsrequired.contains(itemnames)) {
				j++;
				itemname.findElement(By.xpath("following-sibling::div//button[text()='ADD TO CART']")).click();
				// we dont need break for selecting multiple items - break;
				if (j == name.length)
 
				{
					break;
				}
			}
 
		}
 
		 */
		
		
	}

}
