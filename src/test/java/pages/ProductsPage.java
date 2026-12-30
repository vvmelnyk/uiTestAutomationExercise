package pages;

import components.CartModalComponent;
import components.CatalogSidebarComponent;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ProductsPage extends AbstractPage {

    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".features_items h2.title")
    private WebElement productsTitle;

    @FindBy(css = ".features_items .productinfo")
    private List<WebElement> productCards;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductsTitle() {
        return textOf(productsTitle);
    }

    public boolean isSearchVisible() {
        return wait.until(ExpectedConditions.visibilityOf(searchInput)).isDisplayed()
                && "Search Product".equals(searchInput.getDomAttribute("placeholder"))
                && searchButton.isDisplayed();
    }

    public ProductsPage enterSearchQuery(String productName) {
        wait.until(ExpectedConditions.visibilityOf(searchInput)).clear();
        searchInput.sendKeys(productName);
        return this;
    }

    public ProductsPage clickSearch() {
        click(searchButton);
        wait.until(ExpectedConditions.textToBePresentInElement(productsTitle, "SEARCHED PRODUCTS"));
        return this;
    }

    public List<String> getProductNames() {
        return wait.until(ExpectedConditions.visibilityOfAllElements(productCards)).stream()
                .map(card -> card.findElement(By.tagName("p")).getText())
                .toList();
    }

    public CartModalComponent addProductToCart(String productName) {
        for (WebElement card : wait.until(ExpectedConditions.visibilityOfAllElements(productCards))) {
            if (productName.equals(card.findElement(By.tagName("p")).getText())) {
                click(card.findElement(By.cssSelector(".add-to-cart")));
                return new CartModalComponent(driver);
            }
        }
        throw new NoSuchElementException("Product not found: " + productName);
    }

    public CatalogSidebarComponent getSidebar() {
        return new CatalogSidebarComponent(driver);
    }
}
