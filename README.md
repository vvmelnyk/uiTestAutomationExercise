# Automation Exercise UI Tests

Java 17+, Maven, Selenium WebDriver, TestNG and Chrome. Page Objects use Page Factory and inherit from AbstractPage; shared header, catalog sidebar and cart modal are components.

## Scenarios

- Login and logout with a registered test account, including absence of login error and logged-in header after logout.
- Search for Blue Top, check search results, add to cart, verify the confirmation and exactly one item in the cart.
- Navigate to Women > Dress, verify the category heading and visible products.
- Navigate separately to Polo, verify the brand heading and visible products.

Each scenario starts with a fresh browser session. No purchase or account deletion is performed.

## Run

Configure the registered test account in environment variables AE_EMAIL, AE_PASSWORD and AE_USERNAME or copy local-test.properties.example to local-test.properties and fill in the values. The local file is ignored by Git.

```powershell
mvn test
```

Optional headless run: `mvn test "-Dheadless=true"`.

The scenario tests use explicit waits with the implicit timeout set to zero. To demonstrate implicit waiting separately without mixing the two approaches, run the standalone experiment (not included in the default four scenario tests):

```powershell
mvn test "-Dtest=ImplicitWaitExperiment"
```

Test reports are generated in target/surefire-reports.

Chrome test sessions block third-party advertising requests so interstitial ads do not interrupt the application scenarios.
