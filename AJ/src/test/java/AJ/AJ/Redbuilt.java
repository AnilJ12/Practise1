package AJ.AJ;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Redbuilt {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://nsmfg-staging.redbuilt.com/#/");
		
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 
		 driver.findElement(By.xpath("//input[@type='email']")).sendKeys("anil.kumar@redbuilt.com");
		 driver.findElement(By.id("idSIButton9")).click();
		 System.out.println("Enter the Password");
		 Scanner sc = new Scanner(System.in);
		 String Pass=sc.next();
		 
		 driver.findElement(By.id("i0118")).sendKeys(Pass);
		 driver.findElement(By.xpath("//input[@value='Sign in']")).click();
		 
		 System.out.println("Application open successfully");
		 Thread.sleep(3000);
		// driver.findElement(By.className(".row"));
		 List<WebElement>Modules = driver.findElements(By.xpath("//div[@class='counter']"));
		 System.out.println(Modules.size());
	}

}
