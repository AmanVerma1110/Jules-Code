package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import utils.DriverManager;
import utils.ReportManager;
import utils.ScreenshotUtil;

import java.io.IOException;
import java.lang.reflect.Method;

public class BaseTest {

    protected AndroidDriver driver;
    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeSuite
    public void setupSuite() {
        extent = ReportManager.getInstance();
    }

    @BeforeMethod
    public void setup(Method method) {
        DriverManager.initializeDriver();
        driver = DriverManager.getDriver();
        String description = method.getAnnotation(org.testng.annotations.Test.class).description();
        test = ReportManager.createTest(method.getName(), description);
        test.log(Status.INFO, "Driver initialized");
        test.log(Status.INFO, "Starting test: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getThrowable());
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());
            test.addScreenCaptureFromPath(screenshotPath);
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed");
        } else {
            test.log(Status.SKIP, "Test Skipped");
        }

        DriverManager.quitDriver();
        test.log(Status.INFO, "Driver quit");
    }

    @AfterSuite
    public void tearDownSuite() {
        ReportManager.flush();
    }
}
