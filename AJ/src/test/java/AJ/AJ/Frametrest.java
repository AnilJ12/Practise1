package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Frametrest {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",	"C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
	//To find the total no.of frames.
		//System.out.println(driver.findElements(By.tagName("iframe")).size());
	// To Switch to the Frames and using the Index values.
		//driver.switchTo().frame(0);
	//Using the WebElement we are finding the Frames and switch.
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='demo-frame']")));
		driver.findElement(By.id("draggable")).click();
		
		Actions a = new Actions(driver);
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));
		
		a.dragAndDrop(source, target).build().perform();
	//After the frmaes if we try to found any element otuside the frame it shows the error, to overcome we need to switch back to main.
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//a[text()='Accept']")).click();
		
		
		
		
		
		
		
	}

}
