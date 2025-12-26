package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loctors3 {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();	

// The below xpath written using Parent to Child traverse along with the Sibling.
// (""//parent/Child/following-sibling::Sibling Tag name[index of the sibling if we have multiple]
		
		System.out.println(driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());
		
// The Below Xpath using the Child to Parent traverse
//Syntax - //parent/child/value/parent::parent tag		
	System.out.println(driver.findElement(By.xpath("//header/div/button[1]/parent::div/parent::header/a[2]")).getText());
		
	

	}

}
