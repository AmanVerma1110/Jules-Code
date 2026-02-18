package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.time.Duration;

public class HomePage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By feed = AppiumBy.id("com.instagram.android:id/feed_container");
    private By post = AppiumBy.id("com.instagram.android:id/row_feed_photo_profile_name");
    private By likeButton = AppiumBy.id("com.instagram.android:id/row_feed_button_like");
    private By searchButton = AppiumBy.accessibilityId("Search and Explore");
    private By searchBox = AppiumBy.id("com.instagram.android:id/action_bar_search_edit_text");
    private By userResult = AppiumBy.id("com.instagram.android:id/row_search_user_username");
    private By followButton = AppiumBy.id("com.instagram.android:id/row_profile_header_button_follow");

    private By profileTab = AppiumBy.accessibilityId("Profile");

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void scrollFeed() {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));
        } catch (Exception e) {
            // Ignore if end of list or not scrollable or element not found
        }
    }

    public void likePost() {
        waitUtils.clickWithRetry(likeButton);
    }

    public void openPost() {
        waitUtils.clickWithRetry(post);
    }

    public void returnToFeed() {
        // Assuming there is a back button or swipe back
        driver.navigate().back();
    }

    public void clickSearch() {
        waitUtils.clickWithRetry(searchButton);
    }

    public void searchUser(String username) {
        clickSearch();
        WebElement searchField = waitUtils.waitForVisibility(searchBox);
        searchField.sendKeys(username);
        // Wait for results
        waitUtils.clickWithRetry(userResult);
    }

    public void followUser() {
        // Click first result (handled in searchUser usually but here separating)
        // If profile is opened
        waitUtils.clickWithRetry(followButton);
    }

    public void navigateToProfile() {
        waitUtils.clickWithRetry(profileTab);
    }
}
