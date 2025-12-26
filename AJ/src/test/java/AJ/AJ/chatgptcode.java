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

public class chatgptcode {

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();

	        // Implicit wait (small, global)
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	        // Explicit wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        driver.get("http://www.rahulshettyacademy.com/seleniumPractise/");

	        String[] vname = { "Pomegranate", "Grapes", "Banana", "Pumpkin" };

	        addItems(driver, vname);

	        driver.findElement(By.xpath("//img[@alt='Cart']")).click();
	        driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();

	        // Wait until promo code input is visible
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector("input[placeholder='Enter promo code']")));

	        driver.findElement(By.cssSelector("input[placeholder='Enter promo code']"))
	                .sendKeys("rahulshettyacademy");

	        driver.findElement(By.className("promoBtn")).click();

	        // Wait until promo info text appears
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[@class='promoInfo']")));

	        System.out.println(driver.findElement(
	                By.xpath("//span[@class='promoInfo']")).getText());

	       // driver.quit();
	    }

	    static void addItems(WebDriver driver, String[] vname) {

	        List<WebElement> products = driver.findElements(
	                By.xpath("//h4[@class='product-name']"));

	        List<String> itemsNeeded = Arrays.asList(vname);
	        int count = 0;

	        for (int i = 0; i < products.size(); i++) {

	            String productName = products.get(i).getText()
	                    .split("-")[0].trim();

	            if (itemsNeeded.contains(productName)) {

	                driver.findElements(
	                        By.xpath("//div[@class='product-action']/button"))
	                        .get(i).click();

	                count++;
	                if (count == vname.length) {
	                    break;
	                }
	            }
	        }
	    }
	}
