package components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.AbstractPage;
import pages.LoginPage;
import pages.ProductsPage;

public class HeaderComponent extends AbstractPage {

    @FindBy(xpath = "//a[contains(., 'Logged in as')]")
    private WebElement loggedInAs;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    @FindBy(css = "a[href='/products']")
    private WebElement productsLink;

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public String getLoggedInUser() {
        return textOf(loggedInAs);
    }

    public boolean isLogoutVisible() {
        return wait.until(ExpectedConditions.visibilityOf(logoutLink)).isDisplayed();
    }

    public LoginPage clickLogout() {
        click(logoutLink);
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

    public boolean isLoggedOut() {
        return wait.until(ExpectedConditions.invisibilityOf(loggedInAs))
                && wait.until(ExpectedConditions.invisibilityOf(logoutLink));
    }

    public ProductsPage clickProducts() {
        click(productsLink);
        wait.until(ExpectedConditions.urlContains("/products"));
        return new ProductsPage(driver);
    }
}
