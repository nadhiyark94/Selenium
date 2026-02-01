package week3.day1;

import org.openqa.selenium.chrome.ChromeDriver;

public class ClassWork2 {

	public static void main(String[] args) {
		// Login to fb
		System.setProperty("webdriver.chrome.driver", "./drivers/ChromeDriver.exe");
		
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		driver.findElementById("email").sendKeys("nadhiya.r092789iiit@gmail.com");
		driver.findElementById("pass").sendKeys("rknadhiyark");
		driver.findElementById("loginbutton").click();
		

	}

}
