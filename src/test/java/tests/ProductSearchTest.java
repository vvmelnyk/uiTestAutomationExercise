package tests;

import base.BaseTest;
import components.CartModalComponent;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductsPage;

import java.util.List;
import java.util.Locale;

public class ProductSearchTest extends BaseTest {

    @Test
    public void searchAndAddToCartTest() {
        ProductsPage productsPage = openProductsPage();
        Assert.assertTrue(productsPage.isSearchVisible(), "Search field or button is not visible");

        productsPage.enterSearchQuery("Blue Top").clickSearch();
        Assert.assertEquals(productsPage.getProductsTitle(), "SEARCHED PRODUCTS");

        List<String> productNames = productsPage.getProductNames();
        Assert.assertTrue(productNames.contains("Blue Top"), "Blue Top was not found");
        Assert.assertTrue(productNames.stream().allMatch(name ->
                        name.toLowerCase(Locale.ROOT).contains("blue top")),
                "Search contains a product unrelated to Blue Top");

        CartModalComponent cartModal = productsPage.addProductToCart("Blue Top");
        Assert.assertEquals(cartModal.getModalTitle(), "Added!");
        Assert.assertEquals(cartModal.getModalMessage(), "Your product has been added to cart.");

        CartPage cartPage = cartModal.clickViewCart();
        Assert.assertEquals(cartPage.getProductNames(), List.of("Blue Top"));
        Assert.assertEquals(cartPage.getQuantity("Blue Top"), 1);
        Assert.assertFalse(cartPage.isEmptyMessageVisible(), "Empty cart message is displayed");
    }
}
