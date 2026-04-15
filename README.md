# ✈️ BlazeDemo - Selenium Automated Test Suite

Automated end-to-end test scripts built with **Java**, **Selenium WebDriver**, and **TestNG** for the [BlazeDemo](https://blazedemo.com) travel booking demo website. Integrated with **GitHub Actions** and **Jenkins** CI/CD pipelines.

---

## 📁 Project Structure

```
blazedemo-selenium/
├── .github/
│   └── workflows/
│       └── selenium.yml                          # GitHub Actions CI/CD pipeline
├── src/
│   └── test/
│       └── java/
│           └── com/uhachinnam/
│               ├── base/
│               │   └── BaseTest.java             # WebDriver setup, teardown, screenshots
│               └── tests/
│                   ├── HomePageTest.java          # Homepage title, dropdowns, flight search
│                   ├── FlightSearchTest.java      # Flight results table validation
│                   ├── BookingFlowTest.java       # End-to-end booking with form fill
│                   └── NavigationTest.java        # Links and page navigation
├── reports/
│   └── screenshots/                              # Auto-captured screenshots from test runs
├── testng.xml                                    # TestNG suite configuration
├── Jenkinsfile                                   # Jenkins CI/CD pipeline
├── pom.xml                                       # Maven dependencies and build config
├── .gitignore
└── README.md
```

---

## 🛠️ Tech Stack

| Tool              | Purpose                             |
|-------------------|-------------------------------------|
| Java 17+          | Programming language                |
| Selenium WebDriver| Browser automation framework        |
| TestNG            | Test runner and assertions          |
| WebDriverManager  | Automatic browser driver management |
| Maven             | Build and dependency management     |
| GitHub Actions    | Cloud CI/CD pipeline                |
| Jenkins           | On-premise CI/CD pipeline           |

---

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher (JDK)
- Maven 3.8+
- Google Chrome browser

### Run Tests

1. **Clone the repository**
   ```bash
   git clone https://github.com/UhaChinnam/blazedemo-selenium.git
   cd blazedemo-selenium
   ```

2. **Run all tests**
   ```bash
   mvn clean test
   ```

3. **Run a specific test class**
   ```bash
   mvn test -Dtest=HomePageTest
   mvn test -Dtest=FlightSearchTest
   mvn test -Dtest=BookingFlowTest
   mvn test -Dtest=NavigationTest
   ```

4. **Run a specific test method**
   ```bash
   mvn test -Dtest=HomePageTest#testHomePageTitle
   ```

---

## 📋 Test Coverage

| # | Test Class          | Scenario                                          | Page Tested        |
|---|---------------------|---------------------------------------------------|--------------------|
| 1 | `HomePageTest`      | Verify page title and welcome heading             | `/index.php`       |
| 2 | `HomePageTest`      | Verify departure/destination dropdowns have options| `/index.php`       |
| 3 | `HomePageTest`      | Search flights Portland → Berlin                  | `/index.php`       |
| 4 | `FlightSearchTest`  | Verify flight results table has rows              | `/reserve.php`     |
| 5 | `FlightSearchTest`  | Verify table column headers                        | `/reserve.php`     |
| 6 | `FlightSearchTest`  | Choose a flight navigates to purchase page        | `/reserve.php`     |
| 7 | `BookingFlowTest`   | Verify all purchase form fields exist             | `/purchase.php`    |
| 8 | `BookingFlowTest`   | Complete end-to-end booking with confirmation     | `/confirmation.php`|
| 9 | `NavigationTest`    | Verify home link navigation                        | `/index.php`       |
| 10| `NavigationTest`    | Verify destination of the week link               | `/vacation.html`   |
| 11| `NavigationTest`    | Verify brand link points to homepage              | `/index.php`       |

---

## 📸 Screenshot Proofs

Every test automatically captures a screenshot after execution (pass or fail) and saves it to `reports/screenshots/`.

---

## ⚙️ CI/CD Integration

### GitHub Actions
Tests run automatically on every `push` or `pull request` to the `main` branch via `.github/workflows/selenium.yml`.

### Jenkins
A `Jenkinsfile` is included. To set it up:
1. Create a new **Pipeline** job in Jenkins
2. Set **Definition** to *Pipeline script from SCM*
3. Set **Repository URL** to `https://github.com/UhaChinnam/blazedemo-selenium.git`
4. Set **Branch Specifier** to `*/main`
5. Save and click **Build Now**

---

## 👤 Author

**Uha Chinnam** — [GitHub](https://github.com/UhaChinnam)

---

## 📄 License

This project is for educational and practice purposes.
