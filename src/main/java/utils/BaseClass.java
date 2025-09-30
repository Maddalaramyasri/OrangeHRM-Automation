package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	public static WebDriver driver;
	
	public static void initializeDriver() {
		System.setProperty("webDriver.chrome.driver", "C:\\drivers\\chromedriver.exe");
		
		
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	public static void quitDriver() {
		driver.quit();
	}

}
