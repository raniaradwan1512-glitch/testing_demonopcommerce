# Selenium Test Automation Suite – nopCommerce

## Overview

This project is an automated test suite built using **Selenium 4**, **Java**, **TestNG**, and **Maven** for the demo e-commerce website:

`https://demo.nopcommerce.com`

The framework follows the **Page Object Model (POM)** design pattern to ensure maintainability, readability, and scalability.

The automated test scenarios cover:

* User Registration
* User Login
* Shopping Cart functionality

---

## Tech Stack

* Java
* Selenium WebDriver 4
* TestNG
* Maven
* Page Object Model (POM)

---

## Project Structure

```plaintext
rania_test/
│── src/
│   ├── main/
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   ├── BasePage.java
│       │   │   └── BaseTest.java
│       │   │
│       │   ├── listeners/
│       │   │   └── TestListener.java
│       │   │
│       │   ├── pages/
│       │   │   ├── CartPage.java
│       │   │   ├── LoginPage.java
│       │   │   └── RegistrationPage.java
│       │   │
│       │   ├── tests/
│       │   │   ├── TestCart.java
│       │   │   ├── TestLogin.java
│       │   │   └── TestRegistration.java
│       │   │
│       │   └── utils/
│       │       ├── ConfigReader.java
│       │       └── ScreenshotUtil.java
│       │
│       └── resources/
│           ├── config.properties
│           └── testng.xml
│
│── pom.xml
└── README.md
```

---

## Framework Features

* **Page Object Model (POM)** design pattern
* **Reusable Base Classes** for common setup and actions
* **Custom TestNG Listener** for automatic screenshot capture on test failure
* **Configuration Management** using `config.properties`
* **TestNG XML Suite Execution**
* Clean and maintainable project structure

---

## Prerequisites

Before running the project, make sure the following are installed:

* **Java JDK 11 or above**
* **Maven**
* **Google Chrome Browser**
* **IntelliJ IDEA / Eclipse**

Verify installation:

```bash
java -version
mvn -version
```

---

## Configuration

Project configurations are stored in:

```plaintext
src/test/resources/config.properties
```

The TestNG suite file is located at:

```plaintext
src/test/resources/testng.xml
```

The suite includes:

### Test Classes

* `TestRegistration`
* `TestLogin`
* `TestCart`

### Test Parameters

The framework uses TestNG parameters such as:

* Base URL
* Login URL
* Register URL
* Email
* Password
* First Name
* Last Name
* Product Quantity

### Listener

A custom TestNG listener is configured:

```xml
<listener class-name="listeners.TestListener"/>
```

This listener automatically captures screenshots whenever a test fails.

---

## Running the Test Suite

### Run from Terminal

Open terminal in the project root and run:

```bash
mvn clean test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml
```

This command executes all test cases configured inside `testng.xml`.

### Run from IDE

#### IntelliJ IDEA

Right-click on:

```plaintext
src/test/resources/testng.xml
```

Then select **Run**.

#### Eclipse

Right-click `testng.xml`

Select:

**Run As → TestNG Suite**

---

## Test Cases Covered

### Registration

* Register a new user successfully
* Register a new user with missing mandatory fields

### Login

* Login with valid credentials
* Login with invalid credentials

### Shopping Cart

* Add product to cart
* update product in cart
* remove product from cart

---

## Screenshot on Failure

Whenever a test fails, a screenshot is automatically captured using:

```plaintext
ScreenshotUtil.java
```

The screenshots help with debugging failed scenarios.

---

## Design Pattern Used

### Page Object Model (POM)

The framework follows the **Page Object Model (POM)** design pattern to:

* Separate UI locators from test logic
* Improve maintainability
* Reduce code duplication
* Increase code reusability

---

## Author

**Rania Radwan**
