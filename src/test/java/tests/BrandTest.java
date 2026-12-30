package tests;

import base.BaseTest;
import components.CatalogSidebarComponent;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class BrandTest extends BaseTest {

    @Test
    public void poloBrandTest() {
        ProductsPage productsPage = openProductsPage();

        CatalogSidebarComponent sidebar = productsPage.getSidebar();
        Assert.assertEquals(sidebar.getBrandsTitle(), "BRANDS");
        Assert.assertTrue(sidebar.isPoloVisible(), "Polo brand is not visible");

        ProductsPage poloPage = sidebar.clickPolo();
        Assert.assertEquals(poloPage.getProductsTitle(), "BRAND - POLO PRODUCTS");
        Assert.assertFalse(poloPage.getProductNames().isEmpty(), "Polo brand has no products");
        Assert.assertNotEquals(poloPage.getProductsTitle(), "ALL PRODUCTS");
    }
}
