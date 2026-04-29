package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentmanager {

    public static ExtentReports getReport() {
        ExtentSparkReporter reporter = new ExtentSparkReporter("reports/extent.html");
        reporter.config().setReportName("Automation Report");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        return extent;
    }
}