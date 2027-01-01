# Cucumber SwagLabs

A Java BDD test automation framework for the Swag Labs shop, built with **Cucumber**, **Selenium WebDriver** and **TestNG**, using the **Page Object Model**.

## What it tests

| Feature file | Tag | Scenarios |
|---|---|---|
| `SubmitOrder.feature` | `@Regression` | Logs in, adds a product, checks out and places the order. Runs once for each product in its `Examples` table (2) |
| `ErrorValidations.feature` | `@ErrorValidation` | A locked-out user sees the right error message (1) |

## Tech stack

| Tool | Version | Used for |
|---|---|---|
| Java | 17+ | Language |
| Maven | 3.9+ | Build and dependencies |
| Cucumber | 7.5.0 | Feature files, steps and HTML report |
| Selenium WebDriver | 4.27.0 | Browser automation |
| WebDriverManager | 5.9.2 | Downloads the matching browser driver |
| TestNG | 7.12.0 | Runs the scenarios, in parallel |
| dotenv-java | 3.0.0 | Reading the test login from `.env` |

## Project structure

```
Cucumber_SwagLabs/
├── pom.xml
├── testng.xml                        # Starts the Cucumber runner
├── .env                              # Your test login (you create it, Git ignores it)
├── .github/workflows/
│   └── selenium-tests.yml            # Runs the scenarios on GitHub
└── src/
    ├── main/java/ankuragupta/swaglabs/
    │   ├── AbstractComponents/
    │   │   └── AbstractComponent.java        # Base class for all pages
    │   └── pageobjects/                      # One class per page
    │       ├── LandingPage.java
    │       ├── ProductCatalogue.java
    │       ├── CartPage.java
    │       ├── CheckoutPage.java
    │       ├── ConfirmationPage.java
    │       └── OrderPage.java
    └── test/
        ├── java/
        │   ├── TestComponents/
        │   │   └── BaseTest.java             # Reads settings and opens the browser
        │   └── ankuragupta/swaglabs/
        │       ├── cucumber/
        │       │   ├── SubmitOrder.feature
        │       │   ├── ErrorValidations.feature
        │       │   └── TestNGTestRunner.java # Cucumber options: tags, steps, report
        │       └── stepDefinitions/
        │           └── StepDefinitionImpl.java  # The steps, and closing the browser
        └── resources/
            └── cucumber.properties           # Browser and URL
```

## Prerequisites

- JDK 17 or newer
- Maven 3.9 or newer
- Google Chrome

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/ankyhunk/Cucumber_SwagLabs.git
   cd Cucumber_SwagLabs
   ```

2. Create a file named `.env` in the project folder. The demo usernames and password are shown on the [login page](https://www.saucedemo.com).

   ```properties
   SAUCE_USERNAME=standard_user
   SAUCE_PASSWORD=<password from the login page>
   ```

   `.env` is listed in `.gitignore`. You can also set these two as environment variables instead.

## Running the tests

Run these from the project folder.

| To run | Command |
|---|---|
| All scenarios | `mvn clean test` |
| All scenarios without opening a browser window | `mvn clean test "-Dbrowser=chromeheadless"` |
| Order scenarios only | `mvn clean test "-Dcucumber.filter.tags=@Regression"` |
| Login error scenario only | `mvn clean test "-Dcucumber.filter.tags=@ErrorValidation"` |

You can add these options to any command:

| Option | Effect |
|---|---|
| `"-Durl=https://..."` | Opens this address instead of the one in `cucumber.properties` |
| `"-Dbrowser=..."` | `chrome` (default), `chromeheadless` or `firefox` |

Edge (`"-Dbrowser=edge"`) does not work at the moment, because WebDriverManager 5.9.2 downloads its driver from an address that no longer exists.

### In Eclipse

1. **File → Import → Maven → Existing Maven Projects**, then choose the project folder.
2. Right-click `testng.xml`, then **Run As → TestNG Suite** (needs the TestNG plugin from the Eclipse Marketplace).

### Parallel execution

Two scenarios run at the same time, each in its own browser. To change the number, edit `data-provider-thread-count` in `testng.xml`; `1` runs them one after another.

## Adding scenarios

- **Another product:** add a row to the `Examples` table in `SubmitOrder.feature`. The name must match the name in the shop.
- **A new feature file:** put it in the same folder and tag it `@Regression` or `@ErrorValidation`. Scenarios without one of these tags don't run.

## Report

Each run creates `target/cucumber.html`. When a scenario fails, its screenshot is included in the report.

## GitHub Actions

`.github/workflows/selenium-tests.yml` runs the scenarios on every push and pull request to `main`, and uploads the report. It needs two repository secrets: `SAUCE_USERNAME` and `SAUCE_PASSWORD` (**Settings → Secrets and variables → Actions**).
