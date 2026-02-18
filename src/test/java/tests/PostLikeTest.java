package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class PostLikeTest extends BaseTest {

    @Test(description = "Verify scrolling and liking a post")
    public void likePostTest() {
        LoginPage loginPage = new LoginPage(driver);
        // Assuming user is already logged in or needs login
        // For automation scenarios, usually we login first or have a session setup.
        // I'll assume login is needed for this test as well.
        loginPage.login(utils.ConfigLoader.getProperty("username"), utils.ConfigLoader.getProperty("password"));

        HomePage homePage = new HomePage(driver);

        // Scroll feed
        homePage.scrollFeed();

        // Like a post
        homePage.likePost();
        test.info("Post liked");

        // Open a post and return
        homePage.openPost();
        test.info("Post opened");

        homePage.returnToFeed();
        test.info("Returned to feed");
    }
}
