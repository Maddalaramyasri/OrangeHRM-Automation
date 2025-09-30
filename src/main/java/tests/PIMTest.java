package tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.PIMPage;
import utils.BaseClass;

public class PIMTest extends BaseClass {
	@BeforeClass
    public void setup() {
        initializeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @Test
    public void addEmployeesTest() throws InterruptedException {
        // Login
        LoginPage login = new LoginPage(driver);
        login.enterUsername("Admin");
        login.enterPassword("admin123");
        login.clickLogin();

        // PIM Module
        PIMPage pim = new PIMPage(driver);
        pim.clickPIM();

        // Add multiple employees
        String[][] employees = {
            {"Nadharao", "S"},
            {"Sonika", "B"},
            {"Jaya", "B"}
        };

        for(String[] emp : employees) {
            pim.clickAddEmployee();
            pim.enterEmployeeDetails(emp[0], emp[1]);
            pim.clickSave();
            Thread.sleep(1000);
            pim.clickPIM();
        }

        // Go to Employee List
        pim.goToEmployeeList();
    
    
    //Verify employees
        for(String[] emp : employees) {
            pim.searchEmployeeAndVerify(emp[0], emp[1]);  // search + verify in one step
            Thread.sleep(1000);
        }
    
    
    //Logout from dashboard
    pim.logout();
    }
    
    @AfterClass
    public void teardown() {
    	quitDriver();
    }


}



