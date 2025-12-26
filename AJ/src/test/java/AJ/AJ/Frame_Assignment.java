package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame_Assignment {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/nested_frames");
	//Using Webelement to switch the Frame.	
	//	driver.switchTo().frame(driver.findElement(By.xpath("//frameset/frame[@name='frame-top']")));
	//	driver.switchTo().frame(driver.findElement(By.xpath("//frameset/frame[@name='frame-middle']")));
	//	System.out.println(driver.findElement(By.xpath("//div[text()='MIDDLE']")).getText());
		
	// Using the Index to frame:
		driver.switchTo().frame(0);
		driver.switchTo().frame(1);
		System.out.println(driver.findElement(By.xpath("//div[text()='MIDDLE']")).getText());
		

	}

}
