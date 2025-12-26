package AJ.AJ;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Staticdropdown {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\anil.k.j\\Music\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("http://www.rahulshettyacademy.com/dropdownsPractise/");
		
	// We are storing the webelement of the dropdown which we are selecting to operate
		WebElement staticdropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		
		//Dropdown with select tag - Static dropdown.
	//Here we creating the Select Class object and we are passing the Webelement as an argument.
		Select dropdown = new Select(staticdropdown);
		
	//Here we selecting the options by using the SelectByIndex method
		dropdown.selectByIndex(2);
		
	//Here we can see the selected option by using the getFirstSelectedOption() method.
		System.out.println(dropdown.getFirstSelectedOption().getText());
	
	//Again we are selecting the options by another method selectByVisibleText()
		dropdown.selectByVisibleText("USD");
		System.out.println(dropdown.getFirstSelectedOption().getText());
		
	//Again we are selecting the other option by using the selectByValue("")
		dropdown.selectByValue("INR");
		System.out.println(dropdown.getFirstSelectedOption().getText());
	
	//dropdown.deselectByValue("INR"); //You may only deselect options of a multi-select
		 	
		
	}

}
