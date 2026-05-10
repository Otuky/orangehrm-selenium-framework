# OrangeHRM Selenium Automation Framework

This is a beginner-friendly Selenium automation framework built with Java, Maven, TestNG, and Page Object Model.

## Tech Stack

- Java
- Selenium WebDriver
- Maven
- TestNG
- Page Object Model (POM)
- Eclipse IDE

## Test Coverage

The framework currently covers:

- Valid login test
- Invalid login test
- Logout test
- Dashboard verification
- Screenshot capture on test failure

## Project Structure

```text
src/test/java
├── base
│   └── BaseTest.java
├── listeners
│   └── ScreenshotListener.java
├── pages
│   ├── LoginPage.java
│   └── DashboardPage.java
└── tests
    ├── LoginTest.java
    ├── InvalidLoginTest.java
    └── LogoutTest.java
```

## How to Run

Run the project using Maven:

```bash
mvn test
```

## Test Site

https://opensource-demo.orangehrmlive.com/

## Author

Otuekong Nkwa