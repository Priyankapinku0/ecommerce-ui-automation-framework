# E-Commerce UI Automation Framework

A simple, reliable, and scalable UI automation framework built from scratch for a public e-commerce application.

## Application Automated
This project automates public shopping flows on **Automation Exercise**. The site provides public product, search, cart, and remove-from-cart scenarios that can be run without a mandatory login, captcha, or OTP for the core flows used here. citeturn913325search0

## Objective
This submission is designed to demonstrate:
- framework setup from scratch
- clean project structure
- reusable Page Object Model design
- reliability and easy execution
- scalability for future additions

## Tech Stack
- Java 17
- Selenium WebDriver 4
- JUnit 5
- Maven
- Page Object Model (POM)

## Covered Test Scenarios
The selected test scenarios are based on publicly documented Automation Exercise flows, including home page validation, product details, product search, add to cart, and remove from cart. citeturn913325search0

Implemented scenarios:
1. Verify home page is visible successfully
2. Verify all products page and product details page
3. Search product
4. Add product to cart
5. Remove product from cart

## Project Structure
```text
src
├── main
│   └── java
│       └── com/retail/automation
│           ├── base
│           ├── constants
│           ├── pages
│           └── utils
└── test
    ├── java
    │   └── com/retail/automation/tests
    └── resources
```

## Step-by-Step Execution Flow

### 1. Clone the project
```bash
git clone <your-github-repo-url>
cd ecommerce-ui-automation-framework
```

### 2. Verify prerequisites
Install the following:
- Java 17 or above
- Maven 3.9+
- Chrome / Edge / Firefox browser

### 3. Update configuration if needed
Open:
```text
src/test/resources/config.properties
```

Default values:
```properties
base.url=https://automationexercise.com
browser=chrome
headless=false
implicit.wait.seconds=5
explicit.wait.seconds=15
```

You can change:
- `browser=chrome` to `firefox` or `edge`
- `headless=false` to `true` for headless execution

### 4. Run all tests
```bash
mvn clean test
```

### 5. Run with browser override from command line
```bash
mvn clean test -Dbrowser=firefox
```

### 6. Run in headless mode
```bash
mvn clean test -Dheadless=true
```

### 7. Review results
After execution:
- Maven test results will be available in `target/surefire-reports`
- screenshots can be stored in `target/screenshots` if screenshot handling is extended in future

## Detailed Test Execution Flow

### Scenario 1: Home Page Validation
1. Launch browser
2. Navigate to `https://automationexercise.com`
3. Verify the home page logo and banner text are visible

### Scenario 2: Product Details Validation
1. Launch browser
2. Open home page
3. Click **Products**
4. Verify **All Products** page is visible
5. Click **View Product** on the first product
6. Verify product name, category, price, availability, condition, and brand are visible

### Scenario 3: Search Product
1. Launch browser
2. Open home page
3. Click **Products**
4. Enter a product name in search input
5. Click search button
6. Verify **Searched Products** section is visible

### Scenario 4: Add Product to Cart
1. Launch browser
2. Open home page
3. Click **Products**
4. Add first product to cart
5. Click **View Cart**
6. Verify cart page is visible
7. Verify at least one product is added

### Scenario 5: Remove Product from Cart
1. Launch browser
2. Open home page
3. Click **Products**
4. Add first product to cart
5. Open cart
6. Click delete icon for the product
7. Verify cart becomes empty

## Why This Framework Is Reliable
- reusable base test setup
- centralized configuration
- explicit waits for stable execution
- page-wise separation for maintainability
- browser selection through config or command line

## Why This Framework Is Scalable
You can extend this framework easily by adding:
- login and registration flows
- data-driven testing
- reporting integration (Extent Reports / Allure)
- CI/CD execution using GitHub Actions or Jenkins
- cross-browser parallel execution

## Suggested GitHub Commit Flow
```bash
git init
git add .
git commit -m "Initial UI automation framework setup"
git branch -M main
git remote add origin <your-github-repo-url>
git push -u origin main
```

## Submission Notes
This project intentionally keeps the framework simple and clean, focusing on structure, maintainability, reliability, and ease of execution rather than overengineering.
