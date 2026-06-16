package com.hrms.framework.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HrmsLifecyclePages {
    private WebDriver driver;
    
    private By adminSectionLink = By.id("nav-admin-portal");
    private By addEmployeeBtn = By.cssSelector("button.action-add-user");
    private By empFirstNameField = By.name("emp_firstname");
    private By baseSalaryField = By.name("emp_base_salary");
    private By saveConfigBtn = By.id("submit-hrms-form");
    private By outputStatusAlert = By.className("toast-notification-success");

    public HrmsLifecyclePages(WebDriver driver) { this.driver = driver; }

    public void navigateToEmployeeManagement() {
        driver.findElement(adminSectionLink).click();
        driver.findElement(addEmployeeBtn).click();
    }
    public void inputOnboardingParameters(String name, String salary) {
        driver.findElement(empFirstNameField).sendKeys(name);
        driver.findElement(baseSalaryField).sendKeys(salary);
        driver.findElement(saveConfigBtn).click();
    }
    public String readOperationSystemBannerText() {
        return driver.findElement(outputStatusAlert).getText();
    }
}
