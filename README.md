# TFP: Odoo Testing Project (Manual + API + Automation + performance )

Final project for the DEPI software testing track: manual test design and execution for Odoo, plus a Selenium + TestNG automation suite that covers the same modules.

Manual test cases live in Jira. This repository holds the automation code.

> **Jira board:** https://aya5445010.atlassian.net/jira/software/projects/TFP/boards/3/backlog?atlOrigin=eyJpIjoiNTllNzM3MzI2OWQ2NDRiMWJiMzMxYWViMzU2NDMyMzkiLCJwIjoiaiJ9


---

## Tech stack

| | |
|---|---|
| Language | Java 25 |
| Browser automation | Selenium WebDriver 4.45.0 |
| Test framework | TestNG 7.12.0 |
| Build | Maven (Surefire 3.5.4) |
| Browsers | Edge (default), Chrome, Chrome headless, Firefox |
| Application under test | Odoo demo (`https://demo.odoo.com](https://master.odoo.com/saas_master/demo/`) |

## Project structure

```
Final_Project/
├── pom.xml
├── testng.xml                 # full suite
├── team-testng.xml            # portal + employee side only
├── testNG-logout.xml          # logout cross-browser suite
└── src/
    ├── main/java/
    │   ├── com/tfp/config/    # Config: reads config.properties + env vars
    │   ├── com/tfp/pages/     # page objects (BasePage + one class per page)
    │   └── pages/             # earlier page objects for the module suites
    ├── main/resources/
    │   └── config.properties  # environment and credentials
    └── test/java/
        ├── base/BaseTest.java # browser factory
        └── Tests/             # test classes + shared base classes
```

## Test coverage

432 automated tests across 36 test classes, 106 of them linked to Jira stories by ID.

| Test class | Tests | Jira |
|---|---:|---|
| **Customer Portal (My Account)** | | |
| `MyAccountPortalTests` | 6 | TFP-119 – TFP-241 |
| `AccountNavigationTests` | 8 | TFP-121 – TFP-128 |
| `InvoiceDetailsTests` | 5 | TFP-140 – TFP-144 |
| `OrderTests` | 7 | TFP-219 – TFP-227 |
| `AddressAndNewsletterTests` | 5 | TFP-229 – TFP-242 |
| `PasswordTests` | 3 | TFP-176 – TFP-180 |
| **Public Website (logged out)** | | |
| `RegistrationTests` | 5 | TFP-150 – TFP-158 |
| **Employee Side (Odoo backend)** | | |
| `KitchenDisplayTests` | 4 | TFP-276 – TFP-280 |
| `AccountingDashboardTests` | 18 | TFP-317 – TFP-364 |
| `DocumentsTests` | 10 | TFP-954 – TFP-2740 |
| `ProjectsTests` | 7 | TFP-2676 – TFP-2760 |
| `TimesheetsPlanningTests` | 5 | TFP-2695 – TFP-2713 |
| **Inventory & Barcode** | | |
| `BarcodeScanTests` | 12 | TFP-553 – TFP-564 |
| `InventoryCountTests` | 3 | TFP-571 – TFP-574 |
| **Recruitment** | | |
| `RecruitmentTest` | 62 | TFP-694 – TFP-702 |
| **Earlier module coverage (no Jira IDs yet)** | | |
| `Appointments` | 6 | - |
| `Apps_Tests` | 80 | - |
| `Calendar` | 6 | - |
| `CompanyTest` | 2 | - |
| `Contact_Us_Test` | 8 | - |
| `Contacts` | 5 | - |
| `CrmTest` | 20 | - |
| `DashboardsTest` | 12 | - |
| `DiagnosticTests` | 1 | - |
| `Discuss` | 14 | - |
| `Expenses_Test` | 8 | - |
| `Knowledge` | 6 | - |
| `LogoutTest` | 1 | - |
| `OdooTest` | 16 | - |
| `PosTest` | 15 | - |
| `RentalTest` | 15 | - |
| `SalesTest` | 22 | - |
| `SubscriptionsTest` | 16 | - |
| `ToDo` | 6 | - |
| `TopBarMenuTest` | 9 | - |
| `UserStatusTest` | 4 | - |

*The Jira column shows the range of story IDs referenced in `@Test(description = ...)`. IDs are not always contiguous, and a single story can carry several test methods.*

## How to run

```bash
# whole suite (Surefire picks up **/Tests/*.java)
mvn test

# one class
mvn test -Dtest=SalesTest

# pick the browser: edge (default), chrome, chrome-headless, firefox
mvn test -Dbrowser=chrome

# headless
mvn test -Dheadless=true

# run a TestNG suite file
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

You can also run any suite XML straight from IntelliJ (right-click → Run).

Failed tests save a screenshot to `screenshots/<testMethodName>.png`.

## Configuration

`src/main/resources/config.properties` holds the defaults. Every key can be overridden with an environment variable, which is what you want on CI:

| Property | Env var | Notes |
|---|---|---|
| `use.demo` | `USE_DEMO` | `true` creates a fresh Odoo demo database on each run |
| `demo.url` | `DEMO_URL` | demo entry point |
| `base.url` | `BASE_URL` | set automatically when the demo session starts |
| `db.name` | `DB_NAME` | optional `?db=` filter |
| `test.user` / `test.password` | `TEST_USER` / `TEST_PASSWORD` | customer portal account |
| `admin.user` / `admin.password` | `ADMIN_USER` / `ADMIN_PASSWORD` | backend account |

The values committed here are the public Odoo demo defaults, not real credentials.

## Design notes

- **Page objects.** Every page extends `com.tfp.pages.BasePage`, which wraps explicit waits (`WebDriverWait`, 15s) around visibility, clicks, typing and URL changes, and exposes `showsErrorPage()` so tests can assert that Odoo did not return a 500 or a traceback.
- **Shared browser session.** `DemoSession` creates one WebDriver for the suite, boots the demo database, and switches user by logging out and back in only when the requested user changes. This keeps a 400+ test run from paying the demo-login cost on every method.
- **Role base classes.** `PortalBaseTest` (customer portal, logs in as `portal`), `EmployeeBaseTest` (backend, logs in as `admin` and restores the web client), and `PublicBaseTest` (logged out) each prepare the session and capture a screenshot on failure.
- **Two generations of page code.** The module suites (`SalesTest`, `CrmTest`, `Discuss`, …) use the older `pages` package and start a fresh browser per test. The newer suites use `com.tfp.pages` with the shared session. Both run under the same Maven build.

## Manual testing

Test cases are written in Jira, one story per feature with acceptance criteria, and the test cases as blocks underneath it. Every failed case has a matching bug report.
