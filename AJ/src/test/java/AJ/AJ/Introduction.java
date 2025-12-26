package AJ.AJ;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class Introduction {

    public static void main(String[] args) {
     
        // Set the path for chromedriver.exe
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
        
        // Create ChromeDriver instance
        WebDriver driver = new ChromeDriver();
        
        driver.get("http://www.rahulshettyacademy.com/");
        
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
     
        System.setProperty("webdriver.edge.driver", "C:\\Users\\anil.k.j\\Music\\msedgedriver.exe");
        driver = new EdgeDriver();
        driver.get("http://www.rahulshettyacademy.com/");
        
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        
        driver.close();
        
        //driver.quit();
        
    }
}
