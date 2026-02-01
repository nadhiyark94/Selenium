package practice;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebEle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"./drivers/chromedriver.exe");
		ChromeDriver driver = new ChromeDriver();

		// Set binding
		// maximize the window
		driver.manage().window().maximize();
		// Set timeout
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// load URL
		driver.get("http://www.crystalcruises.com/cruises/calendar?year=2018");
		// Enter user name
		List<WebElement> allQuote = driver.findElementsByLinkText("REQUEST A QUOTE");
		System.out.println(allQuote.size());
		WebElement second = allQuote.get(1);

		second.click();
		
		
		

	}

}
