# Selenium BDD Test Automation Framework

A production-ready test automation framework built with Java, Selenium WebDriver, and Cucumber BDD, demonstrating the Page Object Model design pattern against the [Sauce Demo](https://www.saucedemo.com) e-commerce application.

---

## What This Demonstrates

This project showcases the same framework architecture I built and maintained across **8 enterprise test automation projects** in a live environment — supporting a platform that processed **189,000+ orders**. It reflects the practices, patterns, and tooling used in professional QA engineering roles, including a full migration from JUnit to TestNG.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 11 |
| Browser Automation | Selenium WebDriver 4.18.1 |
| BDD Framework | Cucumber 7 (Gherkin) |
| Test Runner | TestNG 7.8 |
| Driver Management | WebDriverManager 5.6 |
| Reporting | Extent Reports 5 |
| Data Handling | Apache POI |
| Build Tool | Maven |

---

## Architecture & Design Patterns

### Page Object Model (POM)
Each page of the application has a dedicated class encapsulating its locators and interactions. Step definitions never interact with the DOM directly — all UI logic lives in the page layer.

```
src/
├── main/java/
│   ├── factory/        # ThreadLocal WebDriver factory (thread-safe)
│   ├── pages/          # Page Object classes
│   │   ├── LoginPage.java
│   │   ├── InventoryPage.java
│   │   ├── CheckoutPage.java
│   │   ├── CheckoutForm.java
│   │   └── Assertions.java
│   └── util/           # ConfigReader (properties-driven config)
└── test/
    ├── java/
    │   ├── hooks/      # Cucumber lifecycle hooks (browser setup/teardown)
    │   ├── stepdef/    # Step definitions (LoginSteps, ShoppingSteps)
    │   └── testrunner/ # JUnit Cucumber runner
    └── resources/
        ├── features/   # Gherkin feature files
        └── config/     # Environment configuration
```

### Key Design Decisions

**ThreadLocal WebDriver** — `DriverFactory` stores the driver in a `ThreadLocal`, keeping each test thread isolated and making the framework safe for future parallel execution.

**Config-driven** — Base URL, credentials, and browser are all externalised to `config.properties`. Switching environments requires no code changes.

**Separation of concerns** — Gherkin scenarios describe behaviour in plain English; step definitions orchestrate the flow; page objects own all element interactions. Each layer has one responsibility.

**Explicit waits only** — All synchronisation uses `WebDriverWait` with `ExpectedConditions`. No `Thread.sleep` in the production test path.

---

## Test Scenarios

### Login (`login.feature`)
- Successful login with valid credentials
- Login attempt with a locked-out account
- User logout via navigation menu

### Shopping Cart & Checkout (`shopping.feature`)
- Add product to cart and complete full checkout flow
- Add multiple products and verify cart count
- Sort products by price (low to high)
- Sort products by name (A to Z)
- Remove product from cart and verify empty state

---

## Running the Tests

### Prerequisites
- Java 11+
- Maven 3.6+
- Google Chrome (WebDriverManager auto-downloads the driver)

### Run all tests
```bash
mvn test
```

### Run a specific feature
```bash
mvn test -Dcucumber.filter.tags="@login"
```

### Change browser
Edit `src/test/resources/config/config.properties`:
```properties
browser=chrome   # or: firefox, edge, headless
```

### View the report
After a test run, open:
```
test-output/reports/Testresults.html
```

---

## Real-World Context

In a professional capacity I designed and delivered automation frameworks of this architecture for enterprise clients. That work included:

- Building **8 BDD frameworks from scratch** across separate client products
- Automating end-to-end regression suites for a platform processing **189,000+ orders**
- Integrating frameworks into CI/CD pipelines for continuous regression feedback
- Writing maintainable, scalable test suites that non-technical stakeholders could read and contribute to via Gherkin

This project is a clean, public demonstration of that experience.

---

## Configuration Reference

| Property | Default | Description |
|---|---|---|
| `browser` | `chrome` | Browser to run tests in |
| `url` | `https://www.saucedemo.com` | Base URL of the application |
| `username` | `standard_user` | Valid test account username |
| `password` | `secret_sauce` | Test account password |
| `locked.username` | `locked_out_user` | Locked account for negative testing |
