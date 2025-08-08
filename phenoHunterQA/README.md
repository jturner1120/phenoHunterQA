# PhenoHunter QA Automation Suite

This project provides an automated end-to-end test suite for the PhenoHunter application using Java, Maven, Selenium, Cucumber, JUnit, AssertJ, and Allure reporting.

## Prerequisites
- Java 17 or later (JDK)
- Maven 3.8+
- Chrome browser (for initial test runs)
- Git (for version control)

## Project Structure
- `src/test/java/features` – Gherkin feature files
- `src/test/java/steps` – Step definitions
- `src/test/java/pages` – Page Object Model classes
- `src/test/java/support` – Test utilities and base classes
- `src/test/resources` – Test resources and configuration

## Setup
1. Clone the repository:
   ```sh
   git clone <repo-url>
   cd phenoHunterQA
   ```
2. Build and download dependencies:
   ```sh
   cd phenoHunterQA
   mvn clean compile
   ```

## Running Tests
To run all tests and generate an Allure report:
```sh
mvn clean test
```

To view the Allure report (after tests run):
```sh
allure serve target/allure-results
```

## Adding/Editing Tests
- Add new feature files in `src/test/java/features`
- Implement step definitions in `src/test/java/steps`
- Add or update page objects in `src/test/java/pages`

## Notes
- Initial browser support is Chrome. Firefox, Edge, and mobile emulation are planned for future phases.
- Allure and Cucumber JSON reports are generated automatically.
- See `docs/QA_Automation_Checklist.md` for project progress and next steps.

---

_Last updated: August 8, 2025_
