# Automation Exercise UI Tests

Automated UI tests for [Automation Exercise](https://automationexercise.com/) using Java, Maven, Selenium WebDriver and TestNG.

The framework follows the Page Object Model with Page Factory. Page Objects inherit from `AbstractPage`, while the header, catalog sidebar and cart modal are implemented as reusable components.

## Prerequisites

- Java 17 or higher
- Apache Maven
- Google Chrome
- A registered test account on Automation Exercise

## Test Scenarios

1. **Login and Logout** — verify successful authentication, absence of login errors and successful logout.
2. **Product Search and Add to Cart** — search for Blue Top, verify search results, add the product to the cart and verify its name and quantity.
3. **Category Navigation** — navigate to Women > Dress and verify the category heading and available products.
4. **Brand Navigation** — navigate to Polo and verify the brand heading and available products.

Each scenario starts with a fresh browser session. No purchase or account deletion is performed.

## Test Account Configuration

Copy `local-test.properties.example` to `local-test.properties` and provide your registered test account credentials.

Alternatively, configure the following environment variables:

- `AE_EMAIL`
- `AE_PASSWORD`
- `AE_USERNAME`

The local configuration file is excluded from version control.

## Running Tests

Run all four main test scenarios:

```bash
mvn clean test
```

Run tests in headless mode:

```bash
mvn test "-Dheadless=true"
```

Run an individual test class:

```bash
mvn test "-Dtest=ProductSearchTest"
```

## Wait Strategies

The main test scenarios use explicit waits with the implicit timeout set to zero.

To demonstrate implicit waiting separately without mixing the two approaches, run:

```bash
mvn test "-Dtest=ImplicitWaitExperiment"
```

This experiment is not included in the default four scenario tests.

## Test Reports

Test reports are generated in `target/surefire-reports/`.

## Browser Configuration

Chrome test sessions block third-party advertising requests to prevent interstitial ads from interrupting the test scenarios.