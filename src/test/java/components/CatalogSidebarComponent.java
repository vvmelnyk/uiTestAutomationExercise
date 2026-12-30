package components;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.AbstractPage;
import pages.ProductsPage;

public class CatalogSidebarComponent extends AbstractPage {

    @FindBy(css = ".left-sidebar > h2")
    private WebElement categoryTitle;

    @FindBy(css = "a[href='#Women']")
    private WebElement womenLink;

    @FindBy(css = "#Women a[href='/category_products/1']")
    private WebElement dressLink;

    @FindBy(css = ".brands_products h2")
    private WebElement brandsTitle;

    @FindBy(css = ".brands_products a[href='/brand_products/Polo']")
    private WebElement poloLink;

    public CatalogSidebarComponent(WebDriver driver) {
        super(driver);
    }

    public String getCategoryTitle() {
        return textOf(categoryTitle);
    }

    public boolean isWomenVisible() {
        return textOf(womenLink).equalsIgnoreCase("Women");
    }

    public CatalogSidebarComponent expandWomen() {
        click(womenLink);
        wait.until(ExpectedConditions.visibilityOf(dressLink));
        return this;
    }

    public boolean isDressVisible() {
        return textOf(dressLink).equalsIgnoreCase("Dress");
    }

    public ProductsPage clickDress() {
        click(dressLink);
        wait.until(ExpectedConditions.urlContains("/category_products/1"));
        return new ProductsPage(driver);
    }

    public String getBrandsTitle() {
        return textOf(brandsTitle);
    }

    public boolean isPoloVisible() {
        return textOf(poloLink).toUpperCase(java.util.Locale.ROOT).contains("POLO");
    }

    public ProductsPage clickPolo() {
        click(poloLink);
        wait.until(ExpectedConditions.urlContains("/brand_products/Polo"));
        return new ProductsPage(driver);
    }
}
