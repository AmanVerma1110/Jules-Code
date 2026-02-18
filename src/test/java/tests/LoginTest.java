package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.ProfilePage;

public class LoginTest extends BaseTest {

    @Test(description = "Verify valid login and profile elements")
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(utils.ConfigLoader.getProperty("username"), utils.ConfigLoader.getProperty("password"));

        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login was not successful");

        // Profile Verification
        HomePage homePage = new HomePage(driver);
        homePage.navigateToProfile();

        ProfilePage profilePage = new ProfilePage(driver);
        Assert.assertTrue(profilePage.isEditProfileVisible(), "Edit Profile button not visible");
        Assert.assertTrue(profilePage.isFollowersVisible(), "Followers count not visible");
        Assert.assertTrue(profilePage.isFollowingVisible(), "Following count not visible");

        // Log profile username
        String username = profilePage.getUsername();
        test.info("Logged in as: " + username);
    }
}
