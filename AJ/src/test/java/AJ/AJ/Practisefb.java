package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Practisefb {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		
		driver.findElement(By.name("firstname")).sendKeys("AJ"); //CSS selector with Name.
		
		driver.findElement(By.name("lastname")).sendKeys("Kumar");
		
		driver.findElement(By.cssSelector("input[name='reg_email__']")).sendKeys("98765432");
		
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("abcd1234");
		
		WebElement DateDp = driver.findElement(By.cssSelector("select._9407._5dba._9hk6._8esg:nth-child(1)"));
		
		Select st = new Select(DateDp);
		
		DateDp.click();
		
		st.selectByIndex(2);
		DateDp.click();
		
		WebElement Monthdp= driver.findElement(By.id("month"));
		Select st1=new Select (Monthdp);
		
		Monthdp.click();
		
		st1.selectByValue("2");
		Monthdp.click();
		
		WebElement YearDp = driver.findElement(By.id("year"));
		Select st2 = new Select(YearDp);
		YearDp.click();
		
		st2.selectByVisibleText("1998");
		YearDp.click();
		
		driver.findElement(By.xpath("//input[@value='2']")).click();
		
		driver.findElement(By.xpath("//button[@name='websubmit']")).click();
		
		
		
		
	
		
		

	}

}
