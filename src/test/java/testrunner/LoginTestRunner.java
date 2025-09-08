package testrunner;

import com.aventstack.extentreports.Status;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import screens.SignIn;
import setup.Setup;
import utils.ExtentTestManager;

@Listeners(listeners.ExtentListener.class)
public class LoginTestRunner extends Setup {

    SignIn signIn;

    @Test(description = "Test valid login with credentials")
    public void setSignInTest() throws InterruptedException {
        ExtentTestManager.getTest().log(Status.INFO, "Starting login test with username: mahedi.hasan@byslglobal.com");
        signIn = new SignIn(driver);

        signIn.signIn("mahedi.hasan@byslglobal.com", "12345678");

        ExtentTestManager.getTest().log(Status.INFO, "Login action completed");
        // Add assertions if needed
        // Example: Assert.assertTrue(someCondition, "Login successful");
    }
}