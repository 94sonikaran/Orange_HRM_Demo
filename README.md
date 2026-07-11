# OrangeHRM UI Automation Framework

A production-style **UI Automation Framework** built using **Java, Selenium WebDriver, TestNG, and Maven** following the **Page Object Model (POM)** design pattern. This project automates the OrangeHRM Demo application and demonstrates industry-standard automation framework practices suitable for SDET and QA Automation roles.

---

## Application Under Test

**Website:** https://opensource-demo.orangehrmlive.com/web/index.php/auth/login

**Demo Credentials**

| Username | Password |
| -------- | -------- |
| Admin    | admin123 |

---

# Tech Stack

* Java 17+
* Selenium WebDriver
* TestNG
* Maven
* Page Object Model (POM)
* Log4j2
* Extent Reports
* Apache POI (Excel)
* JSON Test Data
* Git & GitHub
* GitHub Actions (CI/CD)

---

# Framework Features

* Page Object Model (POM)
* Reusable Page Components
* Cross Browser Execution
* Parallel Test Execution
* Data-Driven Testing
* Explicit Wait Utilities
* Screenshot Capture on Failure
* Retry Analyzer
* Logging using Log4j2
* Extent HTML Reports
* Configurable Environment
* Clean Project Structure
* CI/CD Ready

---

# Project Structure

```text
OrangeHRM-Automation
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── base
│   │   │   ├── config
│   │   │   ├── constants
│   │   │   ├── pages
│   │   │   ├── utilities
│   │   │   ├── listeners
│   │   │   ├── reports
│   │   │   └── enums
│   │
│   └── test
│       ├── login
│       ├── dashboard
│       ├── navigation
│       ├── admin
│       ├── pim
│       ├── leave
│       ├── profile
│       ├── session
│       ├── browser
│       ├── ui
│       ├── smoke
│       └── regression
│
├── resources
│   ├── config
│   ├── testdata
│   └── log4j2.xml
│
├── reports
├── screenshots
├── logs
│
├── pom.xml
├── testng.xml
└── README.md
```

---

# Test Coverage

## Login

* Valid Login
* Invalid Login
* Empty Credentials
* Invalid Username
* Invalid Password
* SQL Injection Validation
* XSS Validation
* Password Mask Verification
* Forgot Password
* Logout

---

## Dashboard

* Dashboard Load
* URL Validation
* Header Validation
* Widget Verification
* Quick Launch Verification

---

## Navigation

* Admin
* PIM
* Leave
* Time
* Recruitment
* My Info
* Performance
* Dashboard
* Directory
* Maintenance
* Claim
* Buzz

---

## User Profile

* Profile Menu
* About
* Support
* Change Password
* Logout

---

## UI Validation

* Logo Verification
* Login Button
* Username Field
* Password Field
* Placeholder Validation
* Required Field Validation
* Responsive Layout

---

## Browser Compatibility

* Google Chrome
* Mozilla Firefox
* Microsoft Edge

---

## Session Validation

* Direct URL Access
* Browser Back Button
* Session Timeout
* Multiple Tabs

---

# Design Pattern

This framework follows the **Page Object Model (POM)**.

Each web page is represented by a dedicated Page Class containing:

* Web Locators
* Page Actions
* Business Methods

This improves:

* Code Reusability
* Maintainability
* Readability
* Scalability

---

# Utilities

The framework includes reusable utilities such as:

* Wait Utility
* Screenshot Utility
* Excel Utility
* JSON Utility
* JavaScript Utility
* Logger Utility
* Property Reader

---

# Reporting

The framework generates detailed execution reports containing:

* Passed Tests
* Failed Tests
* Skipped Tests
* Execution Time
* Failure Screenshots
* Stack Trace

---

# Running the Project

### Clone the Repository

```bash
git clone https://github.com/<your-github-username>/OrangeHRM-Automation.git
```

### Navigate to the Project

```bash
cd OrangeHRM-Automation
```

### Install Dependencies

```bash
mvn clean install
```

### Run All Tests

```bash
mvn test
```

### Run Smoke Suite

```bash
mvn test -DsuiteXmlFile=smoke.xml
```

### Run Regression Suite

```bash
mvn test -DsuiteXmlFile=regression.xml
```

---

# Reports

After execution, reports can be found in:

```text
/reports
```

Screenshots of failed test cases are stored in:

```text
/screenshots
```

Execution logs are stored in:

```text
/logs
```

---

# Continuous Integration

This project supports GitHub Actions for automated execution.

The CI pipeline can be configured to:

* Build the project
* Execute smoke suite
* Execute regression suite
* Publish reports
* Upload execution artifacts

---

# Future Enhancements

* Selenium Grid
* Docker Integration
* Jenkins Pipeline
* Allure Reports
* BrowserStack Integration
* LambdaTest Integration
* REST API Automation Integration
* Database Validation
* Email Report Notifications

---

# Skills Demonstrated

* Java
* Selenium WebDriver
* TestNG
* Maven
* Page Object Model (POM)
* Data-Driven Testing
* Object-Oriented Programming
* Explicit Waits
* Cross-Browser Testing
* Automation Framework Design
* CI/CD Integration
* Git & GitHub
* Logging
* Reporting

---

# Author

**Karan Soni**

QA Automation Engineer | Java | Selenium | TestNG | Maven | REST Assured

GitHub: https://github.com/<your-github-username>

LinkedIn: https://www.linkedin.com/in/<your-linkedin-profile>

---

## License

This project is intended for learning, portfolio demonstration, and interview preparation purposes.
