package testdata;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import initialization.DriverManager;
import pages.LoginPage;
import utilities.LoggerUtil;
import utilities.ExtentReportManager;
import utilities.ScreenshotUtil;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import java.lang.reflect.Method;

public class DemoTestWithScreenshot {

    private LoginPage loginPage;
    private ExtentTest test;

    @BeforeSuite
    public void setupExtent() {
        ExtentReportManager.getExtentReports();
    }

    @AfterSuite
    public void tearDownExtent() {
        ExtentReportManager.flushReports();
    }

    @BeforeMethod
    public void initialSetup(Method method) {
        LoggerUtil.info("Setting up test...");

        // Create Extent test node
        Test testAnnotation = method.getAnnotation(Test.class);
        String testName = method.getName();
        String description = (testAnnotation != null) ? testAnnotation.description() : "";
        test = ExtentReportManager.createTest(testName, description);

        DriverManager.getDriver().manage().window().maximize();
        DriverManager.getDriver().manage().deleteAllCookies();
        loginPage = new LoginPage();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            String screenshotPath = ScreenshotUtil.captureScreenshot(result.getName());
            test.addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped: " + result.getThrowable());
        }

        DriverManager.quitDriver();
        LoggerUtil.info("Finishing test.");
    }

    @Test(priority = 1, description = "Verify login with valid username and valid password")
    public void testValidLogin() {
        loginPage.navigateToLoginPage();
        loginPage.login("valid.username", "valid.password");
        String currentUrl = DriverManager.getDriver().getCurrentUrl();

        test.log(Status.INFO, "Navigated to: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("inventory"), "Expected to land on Products page after valid login.");
    }

    @Test(priority = 2, description = "Verify login with invalid username and invalid password")
    public void testInvalidLogin() {
        loginPage.navigateToLoginPage();
        loginPage.login("invalid.username", "invalid.password");
        String currentUrl = DriverManager.getDriver().getCurrentUrl();

        test.log(Status.INFO, "Navigated to: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with invalid credentials.");
    }

    @Test(priority = 3, description = "Verify login with valid username and invalid password")
    public void testValidUserInvalidPassword() {
        loginPage.navigateToLoginPage();
        loginPage.login("valid.username", "invalid.password");
        String currentUrl = DriverManager.getDriver().getCurrentUrl();

        test.log(Status.INFO, "Navigated to: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with wrong password.");
    }

    @Test(priority = 4, description = "Verify login with invalid username and valid password")
    public void testInvalidUserValidPassword() {
        loginPage.navigateToLoginPage();
        loginPage.login("invalid.username", "valid.password");
        String currentUrl = DriverManager.getDriver().getCurrentUrl();

        test.log(Status.INFO, "Navigated to: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("login"), "Expected to remain on login page with wrong username.");
    }
}
