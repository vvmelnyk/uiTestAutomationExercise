package components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.AbstractPage;
import pages.CartPage;

public class CartModalComponent extends AbstractPage {

    @FindBy(css = "#cartModal .modal-title")
    private WebElement modalTitle;

    @FindBy(css = "#cartModal .modal-body p")
    private WebElement modalMessage;

    @FindBy(css = "#cartModal a[href='/view_cart']")
    private WebElement viewCartLink;

    public CartModalComponent(WebDriver driver) {
        super(driver);
    }

    public String getModalTitle() {
        return textOf(modalTitle);
    }

    public String getModalMessage() {
        return textOf(modalMessage);
    }

    public CartPage clickViewCart() {
        click(viewCartLink);
        wait.until(ExpectedConditions.urlContains("/view_cart"));
        return new CartPage(driver);
    }
}
