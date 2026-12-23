# Web, API and Database Test Automation

[![Tests](https://github.com/Zeliha-2/-web-test-otomasyon/actions/workflows/tests.yml/badge.svg)](https://github.com/Zeliha-2/-web-test-otomasyon/actions/workflows/tests.yml)

A personal QA project. It tests a [demo online shop](https://ecommerce-playground.lambdatest.io), a [practice booking API](https://restful-booker.herokuapp.com) and a sample database.

This project was developed with AI tools.

[Türkçe README](README.tr.md)

## Tests that run on every push

| Area | What is checked | Tests |
|---|---|---|
| Login | Wrong passwords, invalid emails, injection attempts | 24 |
| Search | Products, empty searches, special characters | 18 |
| Cart | Quantities, required options, removing products | 16 |
| Database (H2) | Create, read, update, delete and constraints | 20 |
| Booking API | Create and read bookings, 404 and 403 responses | 4 |

GitHub Actions also runs the Postman regression tests and the SQL data checks.

## Bugs found

- **Shop:** quantity 0 or -1 shows a success message, but the cart stays empty ([report](docs/shop-bug-report.md))
- **Booking API:** five validation bugs, such as accepting a negative price ([reports](api-testing/docs/bug-reports.md))
- **Test project:** REST Assured failed on every 4xx response when Java used the Turkish locale. The tests now use the English locale.

## Manual and API testing

The [api-testing](api-testing) folder has a test plan, test cases, bug reports, a Postman collection and SQL checks.

## How to run

You need JDK 17+, Maven 3.9+ and Google Chrome.

```bash
# API and database tests
mvn test "-Dtest=BookingApiTest,DbTest"

# Browser tests
mvn test "-Dtest=LoginUiTest"
mvn test "-Dtest=SearchUiTest"
mvn test "-Dtest=CartUiTest"
```

Set the environment variable `HEADLESS=true` to run without a browser window. Some database tests are skipped if SQL Server is not available.

## Project structure

| Folder | Content |
|---|---|
| `src/test/java/.../tests` | Test classes |
| `src/test/java/.../pages` | Page objects |
| `src/test/resources/testdata` | Test scenarios in JSON |
| `api-testing` | Manual API testing, Postman and SQL |
| `.github/workflows` | GitHub Actions setup |

**Tools:** Java, Selenium, TestNG, REST Assured, Maven, H2, Postman, SQL, GitHub Actions

## Next steps

The shop was redesigned, so these older tests still need to be updated: Register, Forgot Password, My Account, Account Settings, Newsletter, Wish List, Checkout and the end-to-end flow. The reqres.in tests need an API key.
