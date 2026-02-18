package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class FollowUserTest extends BaseTest {

    @Test(description = "Verify user search and follow functionality")
    public void followUserTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(utils.ConfigLoader.getProperty("username"), utils.ConfigLoader.getProperty("password"));

        HomePage homePage = new HomePage(driver);

        homePage.searchUser("instagram");
        test.info("User searched: instagram");

        homePage.followUser();
        test.info("Follow button clicked");
    }
}
