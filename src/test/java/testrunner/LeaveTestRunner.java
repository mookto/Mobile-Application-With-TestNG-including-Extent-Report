package testrunner;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import screens.Leave;
import screens.SignIn;
import setup.Setup;
import utils.ExtentTestManager;

@Listeners(listeners.ExtentListener.class)
public class LeaveTestRunner extends Setup {

    SignIn signIn;
    Leave leave;

    @Test(description = "Test leave application after login")
    public void LeaveTest() {
        if (driver == null) {
            ExtentTestManager.getTest().log(Status.FAIL, "Driver is null. Cannot proceed with test.");
            Assert.fail("Driver is not initialized.");
        }

        ExtentTestManager.getTest().log(Status.INFO, "Starting leave application test with username: mahedi.hasan@byslglobal.com");

        signIn = new SignIn(driver);
        leave = new Leave(driver);

        try {
            ExtentTestManager.getTest().log(Status.INFO, "Performing login");
            signIn.signIn("mahedi.hasan@byslglobal.com", "12345678");

            ExtentTestManager.getTest().log(Status.INFO, "Applying for leave");
            leave.applyLeave();

            ExtentTestManager.getTest().log(Status.INFO, "Leave application test completed");
            // Add assertion to verify leave application
            // Example: Assert.assertTrue(leave.isLeaveApplied(), "Leave application successful");
        } catch (Exception e) {
            ExtentTestManager.getTest().log(Status.FAIL, "Test failed: " + e.getMessage());
            Assert.fail("Test failed due to: " + e.getMessage());
        }
    }
}