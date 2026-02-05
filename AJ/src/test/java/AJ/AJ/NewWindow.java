package AJ.AJ;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import junit.framework.Assert;

public class NewWindow {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.TAB);
		
		Set<String> windowId = driver.getWindowHandles();
		Iterator<String> ID=windowId.iterator();
		String parentId = ID.next();
		String childId = ID.next();
		
		driver.switchTo().window(childId);
		driver.get("https://rahulshettyacademy.com");
		String CourseName = driver.findElements(By.xpath("//h3[@class='font-bold text-lg group-hover:text-primary transition-colors leading-tight'][1]")).get(0).getText();
		driver.switchTo().window(parentId);
		
		WebElement Name = driver.findElement(By.name("name"));
		Name.sendKeys(CourseName);
	 //Taking screenshot of the particular web element
		File src =Name.getScreenshotAs(OutputType.FILE);
	
	//Time and date as the file name(It takes a screenshot, creates a timestamp-based filename, and saves the image as a PNG file.)
		
	/* 	String time = LocalDateTime.now().toString().replace(":", "-");
		
		FileUtils.copyFile(src, new File(time + ".png"));
	 */
		
	//Get the Height and Width of the Name text field:
		System.out.println(Name.getRect().getDimension().getHeight());
		System.out.println(Name.getRect().getDimension().getWidth());
		
		Assert.assertEquals(CourseName, "Selenium WebDriver with Java - Basics to Advanced");
		
	}

}
