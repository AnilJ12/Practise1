package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class Relative_Locators {

	public static void main(String[] args) {
	//	System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
	
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement e1 =driver.findElement(By.name("email"));
		//Using the above() locator:
		System.out.println(driver.findElement(with(By.tagName("label")).above(e1)).getText());
		
		//using the below() locator:
		
		WebElement DOB = driver.findElement(By.xpath("//label[text()='Date of Birth']"));
		driver.findElement(with(By.tagName("input")).below(DOB)).click();
		
		//Using left locator
		WebElement emp = driver.findElement(By.xpath("//label[text()='Employed']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(emp)).click();
		
		//using right locator
		WebElement id=driver.findElement(By.id("exampleCheck1"));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(id)).getText());
	
	}

}
