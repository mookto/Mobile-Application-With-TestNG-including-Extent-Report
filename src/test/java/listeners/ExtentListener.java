package listeners;

import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentTestManager;
import utils.Utils;

public class ExtentListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.startTest(result.getMethod().getMethodName(), result.getMethod().getDescription());
        ExtentTestManager.getTest().log(Status.INFO, result.getMethod().getMethodName() + " test started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, result.getMethod().getMethodName() + " passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().log(Status.FAIL, result.getMethod().getMethodName() + " failed: " + result.getThrowable().getMessage());

        // Capture screenshot on failure
        AndroidDriver driver = (AndroidDriver) result.getTestContext().getAttribute("driver");
        if (driver != null) {
            try {
                Utils utils = new Utils(driver);
                String screenshotPath = String.valueOf(utils.takeScreenShotBase64(result.getName()));
                ExtentTestManager.getTest().addScreenCaptureFromBase64String(screenshotPath, "Failure Screenshot");
            } catch (Exception e) {
                ExtentTestManager.getTest().log(Status.WARNING, "Failed to capture screenshot: " + e.getMessage());
            }
        } else {
            ExtentTestManager.getTest().log(Status.WARNING, "Driver is null, cannot capture screenshot");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().log(Status.SKIP, result.getMethod().getMethodName() + " skipped");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        // Not implemented
    }

    @Override
    public void onStart(ITestContext context) {
        // Initialize ExtentReports
        ExtentTestManager.getTest();
    }

    @Override
    public void onFinish(ITestContext context) {
        ExtentTestManager.endTest();
    }
}