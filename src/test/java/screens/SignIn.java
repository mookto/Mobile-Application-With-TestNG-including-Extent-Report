package screens;

import com.aventstack.extentreports.Status;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ExtentTestManager;

import java.time.Duration;

public class SignIn {

    AndroidDriver driver;
    WebDriverWait wait;

    @FindBy(xpath="//android.widget.EditText[contains(@hint,'Username')]\n")
    WebElement userName;
    @FindBy(xpath="//android.widget.EditText[contains(@hint,'Password')]\n")
    WebElement txtPassword;
    @FindBy(xpath = "//android.widget.Button[@content-desc='Login']")
    WebElement btnLogin;

    public SignIn(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Wait up to 10 seconds
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void signIn(String username, String password) {

            ExtentTestManager.getTest().log(Status.INFO, "Attempting to enter username: " + username);
            //wait.until(ExpectedConditions.visibilityOf(userName)).clear();
            userName.click();
            userName.sendKeys(username);
            ExtentTestManager.getTest().log(Status.INFO, "Username entered successfully");

            ExtentTestManager.getTest().log(Status.INFO, "Attempting to enter password");
            //wait.until(ExpectedConditions.visibilityOf(txtPassword)).clear();
            txtPassword.click();
            txtPassword.sendKeys(password);
            ExtentTestManager.getTest().log(Status.INFO, "Password entered successfully");

            ExtentTestManager.getTest().log(Status.INFO, "Clicking login button");
            wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
            ExtentTestManager.getTest().log(Status.INFO, "Login button clicked");

    }
}