package setup;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import screens.Logout;
import utils.ExtentTestManager;
import utils.Utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Setup {

    public AndroidDriver driver;
    Logout log;

    @BeforeSuite
    public void setupExtent() {
        // Initialize ExtentReports
        utils.ExtentManager.getInstance();
    }

    @BeforeTest
    public AndroidDriver setup(ITestContext context) throws MalformedURLException {
        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("platformName", "Android");
        caps.setCapability("platformVersion", "YOUR_ANDROID_VERSION"); // e.g., 13
        caps.setCapability("deviceName", "0871933276004103");
        caps.setCapability("udid", "0871933276004103");
        caps.setCapability("automationName", "UiAutomator2");

        // Already installed app
        caps.setCapability("appPackage", "ai.smartoffice");
        caps.setCapability("appActivity", ".MainActivity");
        caps.setCapability("noReset", true);

        URL url = new URL("http://127.0.0.1:4723");
        driver = new AndroidDriver(url, caps);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        context.setAttribute("driver", driver);
        return driver;
    }

    @AfterMethod
    public void screenShot(ITestResult result) {
        Utils util = new Utils(driver);
        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                String screenshotPath = util.takeScreenShot(result.getName());
                ExtentTestManager.getTest().fail("Test Failed").addScreenCaptureFromPath(screenshotPath);
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                ExtentTestManager.getTest().pass("Test Passed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @AfterTest
    public void closeApp() {
        if (driver != null) {
            try {
                log = new Logout(driver);
                log.logout();
            } catch (Exception e) {
                System.out.println("Failed to logout: " + e.getMessage());
            } finally {
                driver.quit();
            }
        }
        ExtentTestManager.endTest(); // Flush report
    }
}
