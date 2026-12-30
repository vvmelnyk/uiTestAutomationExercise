package tests;

import base.BaseTest;
import components.HeaderComponent;
import config.TestAccount;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginAndLogoutTest() {
        TestAccount account = TestAccount.load();
        HomePage homePage = openHomePage();

        LoginPage loginPage = homePage.clickSignupLogin();
        Assert.assertEquals(loginPage.getTitle(), "Automation Exercise - Signup / Login");
        Assert.assertEquals(loginPage.getLoginFormTitle(), "Login to your account");
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form is incomplete");

        homePage = loginPage.enterEmail(account.email())
                .enterPassword(account.password())
                .clickLogin();

        HeaderComponent header = homePage.getHeader();
        Assert.assertFalse(loginPage.isLoginErrorVisible(), "Login error is displayed");
        Assert.assertEquals(header.getLoggedInUser(), "Logged in as " + account.username(),
                "Incorrect logged-in username");
        Assert.assertTrue(header.isLogoutVisible(), "Logout link is not visible");
        Assert.assertEquals(homePage.getTitle(), "Automation Exercise");

        loginPage = header.clickLogout();
        Assert.assertEquals(loginPage.getTitle(), "Automation Exercise - Signup / Login");
        Assert.assertEquals(loginPage.getLoginFormTitle(), "Login to your account");
        Assert.assertTrue(loginPage.isLoginFormVisible(), "Login form is not visible after logout");
        Assert.assertTrue(header.isLoggedOut(), "Logged-in user or Logout is still displayed");
    }
}
