package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;
import pages.ProductsPage;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1440,1000");
        }
        ChromeDriver chrome = new ChromeDriver(options);
        driver = chrome;
        // Third-party advertisements can interrupt unrelated application scenarios.
        chrome.executeCdpCommand("Network.enable", Map.of());
        chrome.executeCdpCommand("Network.setBlockedURLs", Map.of("urls", List.of(
                "*://*.googlesyndication.com/*",
                "*://*.doubleclick.net/*",
                "*://*.googleadservices.com/*"
        )));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        if (!Boolean.getBoolean("headless")) {
            driver.manage().window().maximize();
        }
    }

    protected HomePage openHomePage() {
        HomePage homePage = new HomePage(driver).open();
        Assert.assertEquals(homePage.getTitle(), "Automation Exercise");
        return homePage;
    }

    protected ProductsPage openProductsPage() {
        ProductsPage productsPage = openHomePage().getHeader().clickProducts();
        Assert.assertEquals(productsPage.getTitle(), "Automation Exercise - All Products");
        Assert.assertEquals(productsPage.getProductsTitle(), "ALL PRODUCTS");
        return productsPage;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
