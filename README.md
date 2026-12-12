# Hotel Booking Hybrid API + UI Automation Framework

A clean, **SDET automation framework** combining **RestAssured (API)** and **Selenium 4 (UI)** under a single **Cucumber 7 BDD + TestNG** project.

- **API Under Test:** `https://restful-booker.herokuapp.com` (Restful-Booker API)
- **UI Under Test:** `https://automationintesting.online` (Shady Meadows B&B — Restful-Booker Platform)

## Tech Stack
- **Java 21** + **Maven** (`mvnw.cmd` / `./mvnw`)
- **Selenium 4** (Page Object Model + automatic ChromeDriver via Selenium Manager)
- **RestAssured 5.5** (shared `RequestSpecBuilder` + Jackson POJOs)
- **Cucumber 7 BDD** + **TestNG** (tag-based execution: `@api`, `@ui`, `@smoke`, `@regression`)
- **GitHub Actions CI** (`.github/workflows/ci.yml`)

## Project Structure
```text
├── pom.xml
├── testng.xml
├── .github/workflows/ci.yml
└── src
    ├── main
    │   ├── java/com/hotelbooking/
    │   │   ├── api/
    │   │   │   ├── BaseApiClient.java
    │   │   │   └── BookingApiClient.java
    │   │   ├── config/ConfigManager.java
    │   │   ├── models/
    │   │   │   ├── AuthRequest.java
    │   │   │   ├── Booking.java
    │   │   │   └── BookingDates.java
    │   │   ├── pages/
    │   │   │   ├── BasePage.java
    │   │   │   ├── HomePage.java
    │   │   │   └── AdminPage.java
    │   │   └── utils/DriverManager.java
    │   └── resources/config.properties
    └── test
        ├── java/com/hotelbooking/
        │   ├── hooks/Hooks.java
        │   ├── runners/TestRunner.java
        │   └── stepdefs/
        │       ├── BookingApiSteps.java
        │       └── HotelUiSteps.java
        └── resources/features/
            ├── booking_api.feature
            └── hotel_ui.feature
```

## Key Features
- **API-only browser skipping:** `@Before("@ui")` / `@After("@ui")` hooks start Chrome only for UI scenarios so API tests execute rapidly.
- **Chained API CRUD lifecycle:** `POST /auth` → `POST /booking` → `GET /booking/{id}` → `PUT` → `PATCH` → `DELETE` → `GET` returns `404`.
- **Negative & security testing:** Invalid booking ID (`404`), unauthorized delete without token (`403`), empty contact form validation, and invalid admin login.
- **Failure screenshots:** Automatically attached to the Cucumber HTML report on UI scenario failure.
- **Environment/browser overrides:** Configure via `-Dbrowser=edge`, `-Dheadless=false`, or `-Dcucumber.filter.tags="@api"`.

## How to Run
```bash
# Run all API + UI tests
.\mvnw.cmd test

# Run only API tests
.\mvnw.cmd test -Dcucumber.filter.tags="@api"

# Run only UI tests in a visible Chrome window
.\mvnw.cmd test -Dcucumber.filter.tags="@ui" -Dheadless=false

# Run only smoke tests
.\mvnw.cmd test -Dcucumber.filter.tags="@smoke"
```

## Reports
After execution, open:
- `target/cucumber-report.html`
- `target/cucumber-report.json`
