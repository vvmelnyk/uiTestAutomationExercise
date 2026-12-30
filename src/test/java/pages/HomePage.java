package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import components.HeaderComponent;

public class HomePage extends AbstractPage {

    @FindBy(linkText = "Signup / Login")
    private WebElement signupLoginLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get("https://automationexercise.com/");
        return this;
    }

    public LoginPage clickSignupLogin() {
        click(signupLoginLink);
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

    public boolean isSignupLoginPresent() {
        return signupLoginLink.isDisplayed();
    }

    public HeaderComponent getHeader() {
        return new HeaderComponent(driver);
    }
}
