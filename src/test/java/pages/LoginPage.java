package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends AbstractPage {

    @FindBy(css = ".login-form h2")
    private WebElement loginFormTitle;

    @FindBy(css = "[data-qa='login-email']")
    private WebElement emailInput;

    @FindBy(css = "[data-qa='login-password']")
    private WebElement passwordInput;

    @FindBy(css = "[data-qa='login-button']")
    private WebElement loginButton;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public String getLoginFormTitle() {
        return textOf(loginFormTitle);
    }

    public boolean isLoginFormVisible() {
        return wait.until(ExpectedConditions.visibilityOf(emailInput)).isDisplayed()
                && "Email Address".equals(emailInput.getDomAttribute("placeholder"))
                && passwordInput.isDisplayed()
                && "Password".equals(passwordInput.getDomAttribute("placeholder"))
                && loginButton.isDisplayed()
                && "Login".equals(loginButton.getText());
    }

    public LoginPage enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);
        return this;
    }

    public HomePage clickLogin() {
        click(loginButton);
        return new HomePage(driver);
    }

    public boolean isLoginErrorVisible() {
        return driver.findElements(By.xpath("//div[contains(@class,'login-form')]//p[contains(.,'Your email or password is incorrect!')]"))
                .stream().anyMatch(WebElement::isDisplayed);
    }
}
