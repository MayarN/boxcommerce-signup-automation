# BoxCommerce Signup Automation

This project automates the **sign-up flow** of [BoxCommerce](https://dashboard-uat.boxcommerce.com) using **Selenium WebDriver**, **TestNG**, and the **Page Object Model (POM)** design pattern.

---

## 📌 Project Structure

BoxCommerceSign-upAutomation
├── src
│ ├── main/java/pages # Page Object classes
│ ├── test/java/tests # Test classes
│ └── test/java/base # BaseTest setup/teardown
├── pom.xml # Maven dependencies
├── testng.xml # Test suite config
└── README.md

## ⚙️ Framework, Tools, and Libraries Used

- **Java 17** → main programming language  
- **Selenium WebDriver** → browser automation  
- **TestNG** → test execution, reporting, and assertions  
- **Page Object Model (POM)** → clean structure, reusability, and maintainability  
- **Maven** → dependency management and build tool  
- **Allure Reports** *(optional)* → for professional HTML reports with screenshots  

---

## 🚀 How to Run Tests

1. Clone the repository:
   ```bash
   git clone https://github.com/MayarN/boxcommerce-signup-automation.git
   cd boxcommerce-signup-automation
Run the test suite with Maven:

bash
Copy code
mvn clean test

Viewing Test Results
Option 1: TestNG Default Report

After running tests, open:

/target/surefire-reports/index.html


in your browser.
This report shows how many tests passed/failed.



Option 2: Allure Report (if enabled)

Run:

mvn allure:serve


A local server will open automatically in your browser with a detailed report (steps, screenshots, logs).


📌 Notes

Each test generates a unique email using System.currentTimeMillis() to avoid duplication errors.

You can extend the framework by adding more page objects and test cases.

👩‍💻 Author

Mayar Nabil
Automation QA Engineer
