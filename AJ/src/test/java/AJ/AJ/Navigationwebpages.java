package AJ.AJ;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigationwebpages {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize(); //It will maximize the window screen.
	
		
		driver.get("https://Google.com"); // Get URL - It will wait untill load all  the elemets in the  page.
		
		driver.navigate().to("http://www.rahulshettyacademy.com"); 
	// It will not wait to fully load if partial element present it continues further.
		
		driver.manage().window().minimize(); //It will minimize the window screen.
		
		driver.navigate().back(); //It will navigates the page to back to Google.
		
		driver.navigate().forward(); //It will navigates the page to Rahul shetty academy.
		
		driver.manage().window().fullscreen(); //It will open the window in the full screen.
		
		driver.navigate().refresh(); //It will reload the page.
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		
		
		//driver.close();
		
		
		

	}

}
