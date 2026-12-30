package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

import java.time.Duration;

public class ImplicitWaitExperiment extends BaseTest {

    @Test
    public void implicitWaitForSignupLoginLink() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        HomePage page = new HomePage(driver).open();
        Assert.assertTrue(page.isSignupLoginPresent(), "Signup / Login was not found");
        Assert.assertEquals(driver.getTitle(), "Automation Exercise");
    }
}
