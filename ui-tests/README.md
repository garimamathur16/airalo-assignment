# UI Tests

## Overview

This project contains automated UI tests implemented using **Playwright** and **TypeScript**.

The automated test validates the eSIM package purchase flow by:

1. Opening the website.
2. Searching for a country (e.g. Japan).
3. Selecting the country from the search results.
4. Selecting the **Unlimited Data** plan tab.
5. Selecting a package based on the configured duration (e.g. 7 Days Unlimited).
6. Verifying that the selected package price matches the price displayed next to the **Buy Now** button.

---

## Framework Design

The framework follows the **Page Object Model (POM)** design pattern to separate page interactions from test logic.

### Project Structure

```text
ui-tests/
│
├── pages/
│   ├── BasePage.ts
│   ├── HomePage.ts
│   └── CountryPage.ts
│
├── setup/
│   ├── locator.ts
│   └── eSimPackage.data.ts
│
├── tests/
│   └── esimPackage.spec.ts
│
├── playwright.config.ts
├── package.json
└── README.md
```

### Page Objects

#### BasePage

Contains reusable functionality shared across pages:

* Cookie consent handling
* Common page interactions

#### HomePage

Contains actions related to:

* Opening the website
* Searching for countries
* Selecting a country from the search results

#### CountryPage

Contains actions related to:

* Selecting plan types
* Selecting package durations
* Retrieving package prices
* Retrieving Buy Now price
* Price validation

---

## Test Data

Test data is maintained separately from test implementation.

Example:

```typescript
export const eSimPackageTestData = {
    country: "Japan",
    planType: "Unlimited",
    packageDuration: 7
};
```
---

## Installation

Install project dependencies:

```bash
npm install
```

Install Playwright browsers:

```bash
npx playwright install
```

---



## Running Tests


### Run All Tests

```bash
npm test
```

or

```bash
npx playwright test
```

### Run Tests in Headed Mode

```bash
npm run test:headed
```

### Run Tests in Debug Mode

```bash
npm run test:debug
```

### Run Tests Using Playwright UI

```bash
npm run test:ui
```

---


## Failure Diagnostics

The framework is configured to capture artifacts for failed test executions:

* Screenshot on failure
* Video recording on failure
* Trace collection on retry

Artifacts are stored under:

```text
test-results/
```

and can be reviewed through the Playwright HTML report.

---

## Overview of Approach

Key design decisions:

1. Page Object Model is used to separate test logic from page interactions.
2. Test data is externalized and configurable.
3. Dynamic locators are used for country and package selection.
4. Playwright's built-in waiting mechanisms are used instead of explicit waits.
5. Failure screenshots, videos, and traces are enabled to aid debugging.
6. Locators are scoped whenever possible to reduce test flakiness.

This design allows the framework to be easily extended for additional countries, package types, and future UI test scenarios.