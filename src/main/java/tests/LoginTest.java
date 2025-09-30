package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.LoginPage;
import utils.BaseClass;

public class LoginTest extends BaseClass {
	@BeforeClass
	public void setup() {
		initializeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	public void loginTest() {
		LoginPage login = new LoginPage(driver);
		login.enterUsername("Admin");
		login.enterPassword("admin123");
		login.clickLogin();
	}
	
	@AfterClass
	public void tearDown() {
		quitDriver();
	}
}
