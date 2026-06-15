# Airalo API Tests

Automated API test suite for Airalo Partner API using Java, TestNG, and REST Assured.

---

## Table of Contents

- [Prerequisites](#prerequisites)
- [Project Structure](#project-structure)
- [Setup](#setup)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Test Cases Overview](#test-cases-overview)
- [Approach & Design Decisions](#approach--design-decisions)

---

## Prerequisites

- **Java 21** or higher
- **Maven 3.8+**
- **IDE** (IntelliJ IDEA recommended)

---
## Project Structure

```text
api-tests/ 
├── pom.xml 
└── src/ 
 └── test/ 
   ├── java/ 
   │ └── com.airalo.api/ 
   │     ├── dto/ 
   │         └── OrderRequest.java 
   │     ├── tests/ 
   │     │   ├── BaseTest.java 
   │     │   ├── SubmitESimOrderApiTest.java 
   │     │   ├── GetESimDetailsApiTest.java 
   │     │   └── E2eSubmitAndGetTest.java 
   │     └── utils/ 
   │         ├── ConfigLoader.java 
   │         ├── RequestBuilder.java 
   │         ├── RetryHelper.java 
   │         └── TokenGenerator.java 
   └── resources/ 
   ├── config.properties 
   └── submit-order-schema.json
```
---

## Test Execution
### Install dependencies
```
mvn clean install -DskipTests
```

### Run All Tests
```
mvn clean test
```
### Run a Specific Test Class
```
mvn clean test -Dtest=SubmitESimOrderApiTest mvn clean test -Dtest=GetESimDetailsApiTest mvn clean test -Dtest=E2eSubmitAndGetTest
```
### Run a Specific Test Method
```
mvn clean test -Dtest=SubmitESimOrderApiTest#submitOrderTest mvn clean test -Dtest=GetESimDetailsApiTest#getEsimDetails
```
### Run Multiple Tests
```
mvn clean test -Dtest=SubmitESimOrderApiTest,GetESimDetailsApiTest
```
---

## Test Cases Overview

### 1. SubmitESimOrderApiTest

| Test Method | Description | Expected Result |
|-------------|-------------|-----------------|
| submitOrderTest | Submit a valid order with quantity=1 | 200 OK, order created |
| submitOrderSimQuantityNotAvailableTest | Submit order with quantity exceeding limit | 422 Unprocessable Entity |
| submitOrderBrandSettingDoesntExistTest | Submit order with invalid brand settings | 422 Unprocessable Entity |

### 2. GetESimDetailsApiTest

| Test Method | Description | Expected Result |
|-------------|-------------|-----------------|
| getEsimDetails | Get eSIM details without query params | 200 OK |
| getEsimDetailsWithParam | Get eSIM details with include query params | 200 OK with simable object |
| getEsimDetailsWithInvalidIccid | Get eSIM with invalid ICCID | 404 Not Found |

Note: The getEsimDetails require a valid ICCID from a previously submitted order. For the purpose of testing for assignment, the ICCID used is already existing data. Ideally it should be a seed data created by the SubmitESimOrderApiTest in test setup (before test) to test Get API independently. 

### 3. E2eSubmitAndGetTest

| Test Method | Description | Expected Result |
|-------------|-------------|-----------------|
| submitOrderGetAllEsims | Submit order for 6 SIMs, then validate each SIM | All 6 SIMs created and validated |

---

## Approach & Design Decisions

### 1. Token Management

**Problem:** API has a rate limit of 3 requests/minute for token generation. Token is valid for 24 hours.

**Solution:** TokenGenerator class generates token once using @BeforeSuite hook. Token is stored statically and reused across all tests. All test classes extend BaseTest which handles token generation.

### 2. Rate Limiting Handling

**Problem:** API returns "Too Many Attempts" when rate limited.

**Solution:** RetryHelper class implements automatic retry with exponential backoff. 2-second delay between API requests. Up to 5 retries with increasing delays. Synchronized lock prevents concurrent API calls.

### 3. Request Builder Pattern

**Approach:** Centralized RequestBuilder class handles all API requests. Encapsulates authentication headers, manages request construction, and integrates with RetryHelper for rate limiting.

### 4. Configuration Management

**Approach:** ConfigLoader utility loads properties from config.properties. Base URL, endpoints, and credentials are externalized. Easy to switch between environments.

### 5. Test Data Management

**Approach:** OrderRequest DTO uses Lombok @Builder pattern for clean test data creation. Constants used for test ICCIDs. JSON Schema validation for response structure.

### 6. Assertions

**Approach:** REST Assured fluent assertions with status code validation, JSON path assertions, JSON Schema validation, and Hamcrest matchers.

### 7. Test Independence

**Design:** Each test is independent and can run in isolation. Tests don't depend on execution order. E2E test creates its own data and validates it.

---

## Dependencies

| Library | Version | Purpose |
|---------|---------|---------|
| REST Assured | 5.4.0 | API testing |
| TestNG | 7.11.0 | Test framework |
| Hamcrest | 3.0 | Assertions |
| Jackson Databind | 2.18.2 | JSON processing |
| Lombok | 1.18.38 | Reduce boilerplate |
| JSON Schema Validator | 5.4.0 | Schema validation |

---

