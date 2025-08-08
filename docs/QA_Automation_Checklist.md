# QA Automation Project Checklist – PhenoHunter

## 1. Project Setup
- [x] Initialize Java Maven/Gradle project structure
- [x] Set up Git repository and .gitignore
- [x] Configure Java 17+ (or company standard)
- [x] Install dependencies: Selenium 4, Cucumber, JUnit/TestNG, AssertJ, Allure
- [x] Create base project directory structure (src/test/java, features, steps, pages, support, resources)
- [x] Add README with setup instructions

## 2. Framework & Tooling
- [x] Configure Cucumber runner (JUnit/TestNG)
- [x] Set up Allure reporting integration
- [x] Implement environment config (BASE_URL, credentials, feature flags)
- [x] Add browser driver management (WebDriverManager or similar)
- [x] Implement BaseTest and BasePage classes
- [x] Add explicit wait utilities

## 3. Page Object Model (POM)
- [x] Create Page classes: LoginPage, DashboardPage, PlantFormPage, PlantDetailPage, PlantListPage, CommonComponents
- [x] Implement reusable component objects (modals, toasts, navigation)
- [x] Add selectors using data-testid and robust locators

## 4. Feature Files & Scenarios (Gherkin)
### MVP (@smoke, @core)
- [x] Auth: login, signup, dashboard access
- [x] Plant create (seed), UID visible, copy-to-clipboard toast
- [x] Clone from parent (cXX increments)
- [x] Harvest flow (basic)
- [x] Strain Registry reuse

### Regression/Stretch
- [x] Plant list sorting/filtering
- [x] Edit diary, add photo
- [x] Competition: submit, vote, winner banner
- [x] Mobile viewport checks
- [x] Accessibility spot checks

## 5. Step Definitions & Test Data
- [x] Implement step definitions for auth.feature
- [x] Implement step definitions for remaining features
- [ ] Create automation user management (test creds, data cleanup)
- [ ] Add unique plant name generation
- [ ] Implement API/DB seeding hooks (if available)

## 6. CI/CD & Reporting
- [ ] Allure HTML report and Cucumber JSON artifacts
- [ ] Screenshot capture on failure

## 8. Documentation & Best Practices
- [ ] Document test architecture and conventions
- [ ] Add code comments and usage examples
- [ ] Maintain checklist and progress tracking
- [ ] Weekly triage and dashboard for trends

---

_Last updated: August 8, 2025_
