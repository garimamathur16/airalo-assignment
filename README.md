# Project Overview
Automation solution for:

1. UI Automation
2. API Automation

---
## Tech Stack
### UI:
- Playwright
- TypeScript

### API:
- Java
- RestAssured
- TestNG

---
## Prerequisites
Java 17+
Maven 3.9+
NodeJS 20+

---
## Run API Tests
```
cd api-tests

mvn clean test
```
Read more about running API tests [here](api-tests/README.md)

---
## Run UI Tests
```
cd ui-tests

npm install

npx playwright install

npm test   
``` 

Read more about running UI tests [here](ui-tests/README.md)

---
## Test Cases Covered
UI
*  Search country
*  Select unlimited package
*  Verify package price
*  Verify Buy Now price

API
*  Submit order successful
*  Submit order validation
*  Invalid quantity
*  Invalid brand settings
*  Optional fields
*  Get eSIM details
*  Invalid ICCID
*  End-to-end flow (post + get API)