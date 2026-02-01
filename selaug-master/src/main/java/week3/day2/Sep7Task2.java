package week3.day2;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sep7Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./drivers/ChromeDriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get("http://testleaf.herokuapp.com/pages/checkbox.html");
		
		// script to uncheck the checked checkbox
		
		/*WebElement element = driver.findElementByXPath("//label[text()='Confirm Selenium is checked']/following-sibling::input");
		c
		
		if(element.isSelected())
				{
			element.click();
				}*/
		
		WebElement elements = driver.findElementByXPath("//input[@type='checkbox']");
		
		
	}

}
