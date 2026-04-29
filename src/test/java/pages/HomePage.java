package pages;

import org.openqa.selenium.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.WaitUtil;

public class HomePage {

    WebDriver driver;

    // Logger
    Logger log = LogManager.getLogger(HomePage.class);

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        log.info("HomePage initialized");
    }

    // 🔹 Locators
    private By name = By.id("name");
    private By email = By.id("email");
    private By phone = By.id("phone");

    private By maleRadio = By.id("male");
    private By femaleRadio = By.id("female");

    private By sundayCheckbox = By.id("sunday");

    private By submitBtn = By.xpath("//button[text()='Submit']");

    // Example success / page validation element
    private By headerText = By.xpath("//h2[contains(text(),'Automation')]");

    // 🔹 Actions

    public void enterName(String n) {
        log.info("Entering Name: " + n);
        WaitUtil.waitForElement(driver, name).sendKeys(n);
    }

    public void enterEmail(String e) {
        log.info("Entering Email: " + e);
        WaitUtil.waitForElement(driver, email).sendKeys(e);
    }

    public void enterPhone(String p) {
        log.info("Entering Phone Number");
        WaitUtil.waitForElement(driver, phone).sendKeys(p);
    }

    public void selectGender(String gender) {
        log.info("Selecting Gender: " + gender);

        if (gender.equalsIgnoreCase("male")) {
            WaitUtil.waitForElement(driver, maleRadio).click();
        } else {
            WaitUtil.waitForElement(driver, femaleRadio).click();
        }
    }

    public void selectDay() {
        log.info("Selecting Sunday checkbox");
        WaitUtil.waitForElement(driver, sundayCheckbox).click();
    }

    public void clickSubmit() {
        log.info("Clicking Submit button");
        WaitUtil.waitForElement(driver, submitBtn).click();
    }

    // 🔹 Combined Method
    public void fillForm(String n, String e, String p) {
        log.info("Filling complete form");
        enterName(n);
        enterEmail(e);
        enterPhone(p);
    }

    public void selectOptions() {
        log.info("Selecting form options");
        selectGender("male");
        selectDay();
    }

    public void submitForm() {
        log.info("Submitting form");
        clickSubmit();
    }

    // 🔹 Validation Method
    public boolean isPageLoaded() {
        log.info("Validating page loaded successfully");
        return WaitUtil.waitForElement(driver, headerText).isDisplayed();
    }
}