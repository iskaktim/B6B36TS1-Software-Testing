# **B6B36TS1 Software Testing**

Summer Semester 2026 - Final Project for B6B36TS1 Software Testing

---

# Alza.cz – Test Automation Documentation

## 1. Overview

This project is a semester work for the Software Testing course.  
The main goal is to test the web application Alza.cz using automated Selenium tests.  
The project focuses on real user scenarios such as product search, adding products to the cart, removing products, and sorting products.

---

## 2. Tested Application

The tested application is the Czech e-shop Alza.cz.  
Alza.cz allows users to search for products, open product detail pages, add products to the cart, and continue through the order process.  
The application was selected because it is a real and complex web application with common e-shop functionality.

Tested website:

~~~text
https://www.alza.cz
~~~

---

## 3. Technologies

- Java 25
- Maven
- JUnit 5
- Selenium WebDriver
- ChromeDriver
- Google Chrome
- CSV data provider
- ACTS Pairwise Testing tool

---

## 4. Project Structure

~~~text
src/
 ├── main/
 │   ├── java/
 │   │   └── Main.java
 │   └── resources/
 └── test/
     └── java/
         ├── Data_provider/
         │   ├── CsvAddToCartTest.java
         │   ├── CsvSearchTest.java
         │   └── searchData.csv
         └── Selenium/
             ├── AddToCartTest.java
             ├── AlzaAddRemoveProductTest.java
             ├── SearchInvalidTest.java
             ├── SearchValidTest.java
             └── SortByPriceTest.java
~~~

Additional project files:

~~~text
Alza_Pairwise_Testing.xml
Alza_Pairwise_Testing-output.csv
Dokumentace Testování aplikace Alza.pdf
Model Přidání produktu do košíku.json
Model Vyhledání produktu.json
Tests Přidání produktu do košíku.json
Tests Vyhledání produktu.json
pom.xml
~~~

---

## 5. Test Documentation

The project contains a PDF documentation file written in Czech.

~~~text
Dokumentace Testování aplikace Alza.pdf
~~~

The documentation describes the tested application, test strategy, risk analysis, equivalence classes, boundary values, pairwise testing, process tests, and detailed test scenarios.

Main documented areas:
- application overview
- test strategy
- risk prioritization
- equivalence classes
- boundary value analysis
- pairwise testing
- process testing
- detailed test scenarios

---

## 6. Test Strategy

The testing strategy is focused mainly on system and end-to-end testing.  
Because Alza.cz is an external web application, unit tests for internal application logic are not available.  
Selenium tests simulate real user behavior in the browser.

Main tested areas:
- product search
- valid and invalid search input
- product detail opening
- adding product to cart
- removing product from cart
- increasing product quantity
- sorting products by price

---

## 7. Selenium Tests

### AddToCartTest

Tests the basic process of adding a product to the cart.  
The test searches for a product, opens the first result, clicks the add-to-cart button, and verifies the cart state.

### AlzaAddRemoveProductTest

Tests adding a product to the cart and then removing it.  
This verifies that the cart can be modified correctly after a product is added.

### SearchValidTest

Tests product search with a valid query.  
The test verifies that relevant search results are displayed.

### SearchInvalidTest

Tests product search with an invalid query.  
The test verifies that the application handles invalid input correctly.

### SortByPriceTest

Tests sorting products by price.  
The test verifies that the sorting functionality can be selected and applied.

---

## 8. Data Provider Tests

The project also contains parameterized tests using CSV input data.

CSV file:

~~~text
src/test/java/Data_provider/searchData.csv
~~~

CSV content:

~~~csv
query
iphone
lego
@#$%
~~~

The CSV file is used as a data source for two parameterized JUnit tests.

### CsvAddToCartTest

This test reads product search queries from the CSV file.  
For valid inputs such as `iphone` and `lego`, it searches for the product, opens the result, adds it to the cart, and verifies the cart state.  
For invalid input such as `@#$%`, the test verifies that no product is added.

### CsvSearchTest

This test also reads search queries from the CSV file.  
It only checks the search functionality and verifies how the application reacts to each query.  
Valid inputs are used as positive test cases, while `@#$%` is used as a negative test case.

---

## 9. Pairwise Testing

Pairwise testing was created using the ACTS tool.

Related files:

~~~text
Alza_Pairwise_Testing.xml
Alza_Pairwise_Testing-output.csv
~~~

The tested parameters include search input and product sorting.  
Because only two parameters were used, the generated pairwise output contains all possible combinations.  
This means that the number of test cases was not reduced, but the method still demonstrates pairwise test design.

---

## 10. Test Models

The project contains JSON files with models and tests for selected user processes.

Search process files:

~~~text
Model Vyhledání produktu.json
Tests Vyhledání produktu.json
~~~

Add-to-cart process files:

~~~text
Model Přidání produktu do košíku.json
Tests Přidání produktu do košíku.json
~~~

These files describe process-based testing scenarios.  
They are connected to the main user flows documented in the Czech PDF documentation.  
The processes represent product search and adding a product to the cart.

---

## 11. Main Test Scenarios

### Product Search

The user opens Alza.cz and enters a product name into the search field.  
After submitting the query, the application displays search results.  
The test verifies that the results page is loaded correctly.

Example valid input:

~~~text
iPhone
~~~

Example invalid input:

~~~text
@#$%
~~~

### Add Product to Cart

The user searches for a product and opens one of the search results.  
After opening the product detail page, the user clicks the add-to-cart button.  
The test verifies that the product appears in the cart.

Example input:

~~~text
powerbanka
~~~

### Cart Quantity Change

The user opens the cart after adding a product.  
The test clicks the plus button to increase the product quantity.  
The test verifies that the plus button is visible and clickable.

---

## 12. Notes

The tested website is a live external application.  
Because of this, tests may be affected by changes in the Alza.cz user interface, dynamic loading, cookies, or product availability.  
For this reason, explicit waits are used instead of fixed delays where possible.

---

## 13. Conclusion

This project demonstrates automated testing of a real e-shop using Selenium WebDriver and JUnit 5.  
The implemented tests cover important user actions such as searching, sorting, adding products to the cart, and modifying the cart.  
The Czech documentation provides additional test analysis, test design, process models, and detailed test scenarios.