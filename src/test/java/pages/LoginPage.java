package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class LoginPage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By usernameField = AppiumBy.accessibilityId("Username"); // Example locator strategy
    private By passwordField = AppiumBy.accessibilityId("Password");
    private By loginButton = AppiumBy.id("com.instagram.android:id/log_in_button");
    private By continueAsUserButton = AppiumBy.id("com.instagram.android:id/continue_as_user_button"); // Example
    private By dismissDialogButton = AppiumBy.id("com.instagram.android:id/dialog_close_button");

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void enterUsername(String username) {
        WebElement element = waitUtils.waitForVisibility(usernameField);
        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement element = waitUtils.waitForVisibility(passwordField);
        element.clear();
        element.sendKeys(password);
    }

    public void clickLogin() {
        waitUtils.clickWithRetry(loginButton);
    }

    public void handlePopups() {
        try {
            waitUtils.clickWithRetry(dismissDialogButton);
        } catch (Exception e) {
            // Popup not present, continue
        }
    }

    public boolean isLoginSuccessful() {
        // Wait for Home Page element to appear
        try {
            waitUtils.waitForVisibility(AppiumBy.accessibilityId("Home"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
        handlePopups();
    }
}
