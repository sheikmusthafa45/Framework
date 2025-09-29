package testdata;


import org.testng.ITestResult;
import org.testng.annotations.*;

import java.lang.reflect.Method;

import initialization.DriverManager;
import utilities.ExtentReportManager;
import utilities.LoggerUtil;
import utilities.ScreenshotUtil;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class BaseTest {

    protected ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        ExtentReportManager.getExtentReports();
    }

    @AfterSuite
    public void flushReport() {
        ExtentReportManager.flushReports();
    }

    @BeforeMethod
    public void setUpDriver(Method method) {
        LoggerUtil.info("Setting up driver and test...");

        // Create Extent test
        Test testAnnotation = method.getAnnotation(Test.class);
        String testName = method.getName();
        String description = testAnnotation != null ? testAnnotation.description() : "";
        test = ExtentReportManager.createTest(testName, description);

        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().manage().deleteAllCookies();
    }

    @AfterMethod
    public void tearDownDriver(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            String screenshotPath = ScreenshotUtil.captureScreenshot(result.getName());
            try {
                test.addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                LoggerUtil.error("Failed to attach screenshot: " + e.getMessage());
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        }

        DriverManager.quitDriver();
        LoggerUtil.info("Driver closed.");
    }
}
