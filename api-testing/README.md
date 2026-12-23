# Booking API Testing

A personal practice project that tests [Restful Booker](https://restful-booker.herokuapp.com), a public API made for testing practice. This is not commercial work.

## Contents

| File | Description |
|---|---|
| [Test plan](docs/test-plan.md) | Scope, approach and risks |
| [Test cases](docs/test-cases.md) | 10 test cases with results |
| [Bug reports](docs/bug-reports.md) | 5 bugs with steps to reproduce |
| [Postman collection](postman/restful-booker.postman_collection.json) | API requests with automatic checks |
| [SQL checks](sql/data_checks.sql) | 5 data quality queries on sample data |

## Results (23 December 2026)

- 10 test cases: 5 passed, 5 failed
- Each failed test case is linked to a bug report
- Main finding: the API does not validate booking data correctly

The five failures are expected until the API is fixed. In the collection they are in the `Known bugs` folder. The other five are in `Regression`.

## How to run

Run the commands from the `api-testing` folder.

**API tests:** import the collection into Postman and run it, or use Node.js:

```
npx newman run postman/restful-booker.postman_collection.json
```

**SQL checks** (Python 3, no extra packages):

```
python sql/run_checks.py
```

The SQL checks use a small sample database with deliberate errors. They are not connected to the API.

## Use of AI

Claude (AI) helped create the test cases, Postman collection, SQL queries and documents, and carried out the first test run. The results come from real API responses.
