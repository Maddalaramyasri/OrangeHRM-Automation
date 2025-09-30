package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage {
	WebDriver driver;
	WebDriverWait wait;
	
	public PIMPage(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	By pimMenu = By.xpath("//span[text()='PIM']");
    By addEmployeeBtn = By.xpath("//a[text()='Add Employee']");
    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By saveBtn = By.xpath("//button[@type='submit']");
    By employeeListMenu = By.xpath("//a[text()='Employee List']");
    By profileMenu = By.xpath("//p[@class='oxd-userdropdown-name']");
    By logoutBtn = By.xpath("//a[text()='Logout']");
 // Employee Name input field
    By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']");

    // Dropdown options
    By employeeNameDropdown = By.xpath("//div[@role='listbox']//span");

    // Employee List table rows
    By resultRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");

    //Actions
    public void clickPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
    }

    public void clickAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeBtn)).click();
    }

    public void enterEmployeeDetails(String fName, String lName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
    }

    public void clickSave() {
        driver.findElement(saveBtn).click();
    }

    public void goToEmployeeList() {
        wait.until(ExpectedConditions.elementToBeClickable(employeeListMenu)).click();
    }
    
    public void searchEmployeeAndVerify(String firstName, String lastName) throws InterruptedException {
        String fullName = firstName + " " + lastName;

        // Type in Employee Name field
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeNameField));
        nameField.click();
        nameField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        nameField.sendKeys(Keys.BACK_SPACE);
        Thread.sleep(1000);
        nameField.sendKeys(fullName);

        // Wait for dropdown and get first option
        List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(employeeNameDropdown));

        Thread.sleep(1000);
        if(options.size() > 0) {
            String firstOption = options.get(0).getText().trim();  // first suggestion
            if(firstOption.equals(fullName)) {
                System.out.println(fullName + " - Name Verified");
            } else {
                System.out.println(fullName + " - Not Found");
            }
        } else {
            System.out.println(fullName + " - Not Found");
        }
    }

 
    
    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
    }
    
    
}


