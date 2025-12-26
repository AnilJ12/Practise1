package AJ.AJ;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scope {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
// 1. To Get the total no of links present in the WebPage.
		System.out.println(driver.findElements(By.tagName("a")).size());
		
// 2. How to get the total no of links of footer section/specified section on the page.
		//Limiting WebDriver scope
		WebElement footerdriver = driver.findElement(By.id("gf-BIG"));
		
		System.out.println(footerdriver.findElements(By.tagName("a")).size());

// 3. Getting the links in the particular section
		
	//WebElement columndriver = driver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
	WebElement columndriver = driver.findElement(By.cssSelector("tr td:nth-child(1) ul"));
	int links = (columndriver.findElements(By.tagName("a")).size());
	System.out.println(links);

	// 4. Click on each link in the column and check if the pages are opening.
	for(int i=1; i<links;i++)
	{
		String clickonlinkTab = Keys.chord(Keys.CONTROL, Keys.ENTER);
		columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
		Thread.sleep(5000);
	}

	// Gets Title for all the pages:
	Set<String> abc = driver.getWindowHandles();
	Iterator<String> it = abc.iterator();
	
	while(it.hasNext())
	{
		driver.switchTo().window(it.next());
		System.out.println(driver.getTitle());
		
	}
	
	
	
	
	}

}
