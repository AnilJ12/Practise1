package AJ.AJ;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrolling_Using_JavaScriptExecutor {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor)driver;
	//Scrolling the Webpage.
		js.executeScript("window.scrollBy(0,500)");;
		Thread.sleep(2000);
	//Scrolling the table/component within the window browser. using the DOM Object
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		
	}

}
