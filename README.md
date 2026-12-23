# Web Test Automation Framework

A personal test automation project in Java. It tests the [LambdaTest E-Commerce Playground](https://ecommerce-playground.lambdatest.io), a demo online shop, and the reqres.in practice API.

This project was developed with AI tools.

[Türkçe README](README.tr.md)

## Test coverage

| Layer | Area | Scenarios |
|---|---|---|
| UI | Login, Register, Forgot Password, My Account, Account Settings, Newsletter, Wish List, Search, Cart, Checkout | 202 |
| API | reqres.in endpoints | 32 |
| Database | H2 and SQL Server | 35 |
| End-to-end | Order flow | 4 |
| **Total** | | **273** |

## Main features

- **Data-driven tests:** scenarios are stored in JSON files
- **Page Object Model:** page actions are separate from the tests
- **Backup locators:** if the main locator fails, the framework tries other locators
- **AI failure analysis:** an LLM suggests a possible cause for failed tests (needs an API key)
- **Dashboard:** shows test history, failures and screenshots

## Tools

Java 17, Selenium 4, TestNG, REST Assured, Maven, H2, SQL Server, ExtentReports, Python (Flask)

## How to run

You need JDK 17+, Maven 3.9+ and Google Chrome.

```bash
mvn test "-Dtest=LoginUiTest"
mvn clean test
```

Settings are in `src/test/resources/config/config.properties`. Use environment variables such as `AI_API_KEY` for private values. Some database and end-to-end tests also need SQL Server.

## Known limits

- Some Forgot Password security scenarios are designed to fail
- Automatic Jira issue creation is still in development
- There is no CI/CD pipeline yet
