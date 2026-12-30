package tests;

import base.BaseTest;
import components.CatalogSidebarComponent;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class CategoryTest extends BaseTest {

    @Test
    public void womenDressCategoryTest() {
        ProductsPage productsPage = openProductsPage();

        CatalogSidebarComponent sidebar = productsPage.getSidebar();
        Assert.assertEquals(sidebar.getCategoryTitle(), "CATEGORY");
        Assert.assertTrue(sidebar.isWomenVisible(), "Women category is not visible");

        sidebar.expandWomen();
        Assert.assertTrue(sidebar.isDressVisible(), "Dress subcategory is not visible");

        ProductsPage dressPage = sidebar.clickDress();
        Assert.assertEquals(dressPage.getProductsTitle(), "WOMEN - DRESS PRODUCTS");
        Assert.assertFalse(dressPage.getProductNames().isEmpty(), "Dress category has no products");
        Assert.assertNotEquals(dressPage.getProductsTitle(), "ALL PRODUCTS");
    }
}
