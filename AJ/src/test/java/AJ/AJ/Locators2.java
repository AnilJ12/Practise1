package AJ.AJ;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		String name = "rahul";
		
//	System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
//	WebDriver driver = new ChromeDriver();
	WebDriver driver = new FirefoxDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	// created an class object to call the getPassword method.
	//We can use the Static method while creating the  getPassword method, so we can use directly without creating the object.
	
	Locators2 Pwd = new Locators2();
// It will get the password dynamically.
	String PW = Pwd.getPassword(driver);
	
	driver.get("http://www.rahulshettyacademy.com/locatorspractice/");
	
	driver.findElement(By.id("inputUsername")).sendKeys(name);

	driver.findElement(By.xpath("//div/form/input[@placeholder='Password']")).sendKeys(PW);
	
	driver.findElement(By.className("signInBtn")).click();
	
	Thread.sleep(2000);
 String sm = driver.findElement(By.tagName("p")).getText();
 System.out.println(sm);
	Assert.assertEquals(sm, "You are successfully logged in.");
	Assert.assertEquals(driver.findElement(By.tagName("h2")).getText(), "Hello "+name+ ",");
	
	// only in the Xpath - we can identify the tag name by using the text of the tag, which is not anchor tag(<a>).
	//If we identified the element uniquely we can use the '*' in place of the tag name, 
	
	driver.findElement(By.xpath("//*[text()='Log Out']")).click();
	
	
	}

	public String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("http://www.rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.xpath("//div/a")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Reset Login']")).click();
		//Extracting the text and storing the string value.
		String password = driver.findElement(By.cssSelector("form p")).getText();
		//Please use temporary password 'rahulshettyacademy' to Login. -  this is the text.
		System.out.println(password); //it will print above message.
		// we are splitting based on the ', and it divides into two string array. and again we are divide into string.
		// Spliting the string value and store it in the string array and extract.
		String [] PWD = password.split("'");
		//String ps = PWD[1].split("'")
		//String ps2 = ps[0]
		String pwd1 = PWD[1].split("'")[0];
		return pwd1;

	}
		
	
}
