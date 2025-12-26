package AJ.AJ;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		   System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
	        
		   WebDriver driver = new ChromeDriver();
		//To wait the browser to find the error message for now this script.   
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		   
		   driver.get("http://www.rahulshettyacademy.com/locatorspractice/");
		   driver.findElement(By.id("inputUsername")).sendKeys("Anil");
		   driver.findElement(By.name("inputPassword")).sendKeys("test123");
		   driver.findElement(By.className("signInBtn")).click();
		   System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		   driver.findElement(By.linkText("Forgot your password?")).click();
		   driver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys("Anil");
		   
		   //Using the Xpath and CSS selectors Used by attributes and index
		   driver.findElement(By.xpath("//input[@type='text'][2]")).sendKeys("anil@gmail.com");
		   driver.findElement(By.xpath("//input[@placeholder='Email']")).clear();
		   
		   driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("AJ@gamil.com");
		   
		   //Xpath and CSS selector with the Traverse from parent to child.
		  
		   driver.findElement(By.xpath("//form/input[3]")).sendKeys("345678901");
		   
		   driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
		   
		   System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		   
		   // Xpath &b CSS selector regular expression=(if any part of the existing content changes dynamically)
		   driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		   driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		   driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		   driver.findElement(By.cssSelector("div span")).click();
		   driver.findElement(By.xpath("//button[contains(@class, 'submit')]")).click();
		   
		   
	}

}
