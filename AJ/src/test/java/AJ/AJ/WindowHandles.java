package AJ.AJ;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class WindowHandles {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.xpath("//body/a[@class=\"blinkingText\"]")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentId=it.next();
		String childId = it.next();
		driver.switchTo().window(childId);
		//System.out.println(driver.findElement(By.xpath("//p[@class='im-para red']")).getText());
		System.out.println(driver.findElement(By.className("red")).getText());
		String EmailId = driver.findElement(By.className("red")).getText().split("at")[1].trim().split(" ")[0];
		driver.switchTo().window(parentId);
		driver.findElement(By.cssSelector("#username")).sendKeys(EmailId);
	}

}
