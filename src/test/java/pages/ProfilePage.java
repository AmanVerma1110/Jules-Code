package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class ProfilePage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By profileUsername = AppiumBy.id("com.instagram.android:id/action_bar_title");
    private By followersCount = AppiumBy.id("com.instagram.android:id/row_profile_header_textview_followers_count");
    private By followingCount = AppiumBy.id("com.instagram.android:id/row_profile_header_textview_following_count");
    private By editProfileButton = AppiumBy.accessibilityId("Edit Profile");

    public ProfilePage(AndroidDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public String getUsername() {
        return waitUtils.waitForVisibility(profileUsername).getText();
    }

    public boolean isFollowersVisible() {
        try {
            waitUtils.waitForVisibility(followersCount);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFollowingVisible() {
        try {
            waitUtils.waitForVisibility(followingCount);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEditProfileVisible() {
        try {
            waitUtils.waitForVisibility(editProfileButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
