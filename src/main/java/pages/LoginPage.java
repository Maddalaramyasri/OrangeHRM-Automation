package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	By username = By.xpath("//input[@name = 'username']");
	By password = By.xpath("//input[@name = 'password']");
	By loginBtn = By.xpath("//button[@type='submit']");
	
	public void enterUsername(String user) {
		WebElement u = wait.until(ExpectedConditions.visibilityOfElementLocated(username));
		u.sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		WebElement p = wait.until(ExpectedConditions.visibilityOfElementLocated(password));
		p.sendKeys(pass);
	}
	
	public void clickLogin() {
		WebElement b = wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
		b.click();
	}
}
