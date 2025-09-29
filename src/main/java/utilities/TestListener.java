//package utilities;
//
//import com.aventstack.extentreports.MediaEntityBuilder;
//import org.openqa.selenium.WebDriver;
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//public class TestListener implements ITestListener {
//
//    private static WebDriver driver; // shared driver
//
//    public static void setDriver(WebDriver webDriver) {
//        driver = webDriver;
//    }
//
//    @Override
//    public void onStart(ITestContext context) {
//        ExtentReportManager.getInstance(); // initialize report
//    }
//
//    @Override
//    public void onTestStart(ITestResult result) {
//        ExtentReportManager.createTest(result.getMethod().getMethodName())
//                .info("Test Started: " + result.getMethod().getMethodName());
//    }
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        ExtentReportManager.getTest().pass("Test Passed");
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName());
//        try {
//            ExtentReportManager.getTest().fail("Test Failed: " + result.getThrowable(),
//                    MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
//        } catch (Exception e) {
//            ExtentReportManager.getTest().fail("Test Failed, screenshot not available");
//        }
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        ExtentReportManager.getInstance().flush(); // write report
//    }
//} 