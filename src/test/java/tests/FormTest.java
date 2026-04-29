package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utils.TestData;

public class FormTest extends BaseTest {

    @Test(
            retryAnalyzer = utils.RetryAnalyzer.class,
            dataProvider = "formData",
            dataProviderClass = TestData.class
    )

    public void testForm(String name, String email, String phone) {

        HomePage page = new HomePage(driver);

        log.info("Filling form");

        page.fillForm(name, email, phone);

        log.info("Selecting options");
        page.selectOptions();

        log.info("Submitting form");
        page.submitForm();

        log.info("Verifying title");
        Assert.assertTrue(driver.getTitle().contains("Automation"));

        log.info("Test Passed");
    }
}