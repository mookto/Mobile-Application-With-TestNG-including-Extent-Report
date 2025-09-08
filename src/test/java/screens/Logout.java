package screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ExtentTestManager;

import java.time.Duration;
import java.util.Arrays;

public class Logout {
    AndroidDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Menu\nTab 5 of 5']")
    WebElement drawerBtn;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc='Log out']")
    WebElement logoutBtn;

    public Logout(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void logout() {
        try {
            ExtentTestManager.getTest().log(Status.INFO, "Clicking menu button");
            wait.until(ExpectedConditions.elementToBeClickable(drawerBtn)).click();

            ExtentTestManager.getTest().log(Status.INFO, "Scrolling to logout button");
            scrollToLogout();

            ExtentTestManager.getTest().log(Status.INFO, "Clicking logout button");
            wait.until(ExpectedConditions.elementToBeClickable(logoutBtn)).click();
            ExtentTestManager.getTest().log(Status.INFO, "Logout successful");
        } catch (Exception e) {
            ExtentTestManager.getTest().log(Status.FAIL, "Failed to logout: " + e.getMessage());
            throw new RuntimeException("Logout failed: " + e.getMessage());
        }
    }

    private void scrollToLogout() {
        try {
            // Method 1: Using AppiumBy UiScrollable
            ExtentTestManager.getTest().log(Status.INFO, "Attempting UiScrollable to find 'Log out'");
            WebElement logoutElement = driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                            "new UiSelector().description(\"Log out\"))"));
            wait.until(ExpectedConditions.visibilityOf(logoutElement));
            ExtentTestManager.getTest().log(Status.INFO, "Found 'Log out' using UiScrollable");
        } catch (Exception e) {
            // Fallback: Manual scroll
            ExtentTestManager.getTest().log(Status.WARNING, "UiScrollable failed, attempting manual scroll: " + e.getMessage());
            scrollManually();
        }
    }

    private void scrollManually() {
        try {
            ExtentTestManager.getTest().log(Status.INFO, "Performing manual scroll");
            org.openqa.selenium.Dimension size = driver.manage().window().getSize();
            int startX = size.width / 2;
            int startY = (int) (size.height * 0.8);
            int endY = (int) (size.height * 0.2);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);

            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), startX, endY));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Arrays.asList(swipe));
            ExtentTestManager.getTest().log(Status.INFO, "Manual scroll completed");
        } catch (Exception e) {
            ExtentTestManager.getTest().log(Status.FAIL, "Manual scroll failed: " + e.getMessage());
            throw new RuntimeException("Manual scroll failed: " + e.getMessage());
        }
    }
}