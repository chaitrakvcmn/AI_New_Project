package listeners;

import org.testng.*;
import com.aventstack.extentreports.*;
import org.apache.logging.log4j.Logger;

import utils.*;

public class testlistener implements ITestListener {

    ExtentReports extent = extentmanager.getReport();
    ExtentTest test;

    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
        log.info("Test Started: " + result.getName());

    }

    public void onTestSuccess(ITestResult result) {
        log.info("Test Passed: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        log.error("Test Failed: " + result.getName());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
    }
}