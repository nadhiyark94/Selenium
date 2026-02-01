package week3.day2;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassRoomTask2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./drivers/ChromeDriver.exe");
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		driver.manage().window().maximize();

		driver.get("http://leafground.com/pages/table.html");
		List<WebElement> checkboxes = driver.findElementsByXPath("//input[@type='checkbox']");
				
		//System.out.println(checkboxes.size());
		
		
		int lastcheckbox = checkboxes.size();
		WebElement lche = checkboxes.get(lastcheckbox-2);
		lche.click();
		
		
		




	}

}
