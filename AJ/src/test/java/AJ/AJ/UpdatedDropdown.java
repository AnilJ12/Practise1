package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UpdatedDropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@class=\"paxinfo\"]")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		for(int i=1; i<4; i++)
		{
			driver.findElement(By.xpath("//div/span[3][@id='hrefIncAdt']")).click();	
		}
		driver.findElement(By.cssSelector("input[value='Done']")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
	}
	

}
