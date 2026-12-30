package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends AbstractPage {

    @FindBy(css = "#cart_info_table tbody tr")
    private List<WebElement> cartRows;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getProductNames() {
        return wait.until(ExpectedConditions.visibilityOfAllElements(cartRows)).stream()
                .map(row -> row.findElement(By.cssSelector(".cart_description h4 a")).getText())
                .toList();
    }

    public int getQuantity(String productName) {
        for (WebElement row : wait.until(ExpectedConditions.visibilityOfAllElements(cartRows))) {
            if (productName.equals(row.findElement(By.cssSelector(".cart_description h4 a")).getText())) {
                return Integer.parseInt(row.findElement(By.cssSelector(".cart_quantity button")).getText());
            }
        }
        throw new NoSuchElementException("Cart product not found: " + productName);
    }

    public boolean isEmptyMessageVisible() {
        return driver.findElements(By.id("empty_cart")).stream().anyMatch(WebElement::isDisplayed);
    }
}
