package utilities;

//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//public class ExtentReportManager {
//    private static ExtentReports extent;
//    private static ExtentTest test;
//
//    public static ExtentReports getInstance() {
//        if (extent == null) {
//            ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReport.html");
//            reporter.config().setReportName("Automation Test Report");
//            reporter.config().setDocumentTitle("Test Results");
//
//            extent = new ExtentReports();
//            extent.attachReporter(reporter);
//        }
//        return extent;
//    }
//
//    public static ExtentTest createTest(String testName) {
//        test = getInstance().createTest(testName);
//        return test;
//    }
//
//    public static ExtentTest getTest() {
//        return test;
//    }
//    
//    public static void flushReports() {
//    	if(extent != null) {
//    		extent.flush();
//    	}
//    }
//}


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentTest test;

    private static final String REPORT_PATH = System.getProperty("user.dir") + "/test-output/ExtentReport.html";

    public static ExtentReports getExtentReports() {
        if (extent == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(REPORT_PATH);
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            extent.setSystemInfo("Tester", "Your Name");
            extent.setSystemInfo("Environment", "QA");
        }
        return extent;
    }

    public static ExtentTest createTest(String testName, String description) {
        test = getExtentReports().createTest(testName, description);
        return test;
    }

    public static ExtentTest getTest() {
        return test;
    }

    public static void flushReports() {
        if (extent != null) {
            extent.flush();
        }
    }
}
